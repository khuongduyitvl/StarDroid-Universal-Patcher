package org.stardroid.patcher;

import android.app.*;
import android.os.*;
import android.content.*;
import android.content.pm.*;
import android.graphics.Color;
import android.net.Uri;
import android.provider.Settings;
import android.view.*;
import android.widget.*;
import java.io.*;
import java.security.MessageDigest;
import java.util.Arrays;

public final class MainActivity extends Activity {

    private static final String GAME =
        "org.openbw.androidtest";

    private static final String PAYLOAD =
        "payloads/StarDroid-1.9.40-SP3C.apk";

    private static final String HASH =
        "0C4CA95EAF6B255F2F9812579FC5207ADC2F3F5BB32F99017631A1EF265A88C8";

    private TextView status; private EditText endpoint;
    private Button apply;

    @Override
    public void onCreate(Bundle state) {

        super.onCreate(state);

        LinearLayout layout = new LinearLayout(this);

        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(32, 32, 32, 32);
        layout.setBackgroundColor(Color.rgb(12,19,27));

        TextView title = new TextView(this);

        title.setText("STARDROID");
        title.setTextSize(32);
        title.setTextColor(Color.rgb(185,215,239));
        title.setGravity(Gravity.CENTER);

        layout.addView(title);

        TextView subtitle = new TextView(this);

        subtitle.setText("UNIVERSAL PATCHER V2.2");
        subtitle.setTextSize(17);
        subtitle.setGravity(Gravity.CENTER);

        layout.addView(subtitle);

        status = new TextView(this);

        status.setText(
            "Signed catalog updates\n\n" +
            "Original Multiplayer\n" +
            "Extended Single Player\n" +
            "1700 / 3400 / 5000 / 7500 / 10000 units\n" +
            "Supply 200 / 400\n" +
            "Save / Load / Replay"
        );

        status.setTextSize(16);
        status.setGravity(Gravity.CENTER);
        status.setPadding(0,32,0,32);

        layout.addView(status);

        endpoint = new EditText(this);
endpoint.setHint("HTTPS catalog folder URL");
endpoint.setSingleLine(true);
endpoint.setText(getPreferences(0).getString("endpoint", ""));
layout.addView(endpoint);
apply = new Button(this);
        apply.setText("APPLY PATCH & INSTALL");

        layout.addView(apply);
        Button backup = new Button(this);
        backup.setText("BACKUP / CLEAN INSTALL GUIDE");
        layout.addView(backup);
        backup.setOnClickListener(v -> showMigrationGuide());

        apply.setOnClickListener(v -> begin());

        Button launch = new Button(this);

        launch.setText("OPEN STARDROID");

        layout.addView(launch);

        launch.setOnClickListener(v -> {

            Intent game = getPackageManager()
                .getLaunchIntentForPackage(GAME);

            if (game != null) {
                startActivity(game);
            } else {
                status.setText("StarDroid is not installed.");
            }
        });

        setContentView(layout);
    }

    private void showMigrationGuide() {
        new AlertDialog.Builder(this).setTitle("Backup before clean installation")
            .setMessage("If switching from the official app, export your player profile and saves using StarDroid's backup feature if available. Copy game assets, maps and replays separately to a folder outside Android/data and Android/obb. Verify your backup before uninstalling. Private data may not be accessible on non-root devices. This patcher cannot verify a complete backup. Do not uninstall if anything important is missing. After manually uninstalling the official app in Android Settings, return here and press APPLY. Restore your backup in StarDroid after installation. Updates signed with our key do not require uninstalling.")
            .setPositiveButton("OK", null).show();
    }

    private void begin() {

        if (!getPackageManager().canRequestPackageInstalls()) {

            startActivity(new Intent(
                Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,
                Uri.parse("package:" + getPackageName())
            ));

            status.setText(
                "Allow installation, return and press APPLY again."
            );

            return;
        }

        final String base = endpoint.getText().toString().trim(); getPreferences(0).edit().putString("endpoint", base).apply(); apply.setEnabled(false);

        status.setText("Verifying package...");

        new Thread(() -> {

            try {
                installPayload(base);
            } catch (Exception error) {

                runOnUiThread(() -> {

                    status.setText(error.getMessage());
                    if (error.getMessage() != null && error.getMessage().startsWith("Signature mismatch")) showMigrationGuide();
                    apply.setEnabled(true);
                });
            }

        }).start();
    }

    private long version(PackageInfo info) {

        return Build.VERSION.SDK_INT >= 28
            ? info.getLongVersionCode()
            : info.versionCode;
    }

    private void installPayload(String base) throws Exception {

        File file = new File(getCacheDir(), "payload.apk");

        org.json.JSONObject catalog = CatalogV2.fetch(this, base, file);
        PackageManager pm = getPackageManager();

        PackageInfo candidate = pm.getPackageArchiveInfo(
            file.getAbsolutePath(),
            PackageManager.GET_SIGNATURES
        );

        if (candidate == null ||
            !GAME.equals(candidate.packageName)) {

            throw new IOException("Invalid StarDroid package.");
        }

        if (version(candidate) != catalog.getLong("versionCode") || !catalog.getString("versionName").equals(candidate.versionName) || candidate.signatures == null || candidate.signatures.length != 1 || !CatalogV2.hex(java.security.MessageDigest.getInstance("SHA-256").digest(candidate.signatures[0].toByteArray())).equalsIgnoreCase(CatalogV2.PIN)) {
    file.delete(); throw new IOException("APK identity mismatch");
}
PackageInfo installed = null;

        try {

            installed = pm.getPackageInfo(
                GAME,
                PackageManager.GET_SIGNATURES
            );

        } catch (PackageManager.NameNotFoundException ignored) {}

        if (installed != null) {

            if (version(installed) > version(candidate)) {

                throw new IOException(
                    "Unsupported StarDroid version. " +
                    "No changes were made."
                );
            }

            if (installed.signatures == null ||
                candidate.signatures == null ||
                !Arrays.equals(
                    installed.signatures,
                    candidate.signatures
                )) {

                throw new IOException(
                    "Signature mismatch. Existing StarDroid " +
                    "and game data have not been modified. Back up first; then manually uninstall only if your backup is complete."
                );
            }
        }

        PackageInstaller installer = pm.getPackageInstaller();

        PackageInstaller.SessionParams params =
            new PackageInstaller.SessionParams(
                PackageInstaller.SessionParams.MODE_FULL_INSTALL
            );

        params.setAppPackageName(GAME);
        params.setSize(file.length());

        if (Build.VERSION.SDK_INT >= 31) {
            params.setRequireUserAction(
                PackageInstaller.SessionParams.USER_ACTION_REQUIRED
            );
        }

        int id = installer.createSession(params);

        boolean committed = false;

        try (PackageInstaller.Session session =
                 installer.openSession(id)) {

            try (
                InputStream input = new FileInputStream(file);
                OutputStream output =
                    session.openWrite("base.apk", 0, file.length())
            ) {

                byte[] buffer = new byte[65536];

                int count;

                while ((count = input.read(buffer)) != -1) {
                    output.write(buffer, 0, count);
                }

                session.fsync(output);
            }

            Intent callback =
                new Intent(this, InstallReceiver.class);

            int flags = PendingIntent.FLAG_UPDATE_CURRENT;

            if (Build.VERSION.SDK_INT >= 31) {
                flags |= PendingIntent.FLAG_MUTABLE;
            }

            PendingIntent pending =
                PendingIntent.getBroadcast(
                    this, id, callback, flags
                );

            session.commit(pending.getIntentSender()); getPreferences(0).edit().putLong("sequence", catalog.getLong("sequence")).commit();

            committed = true;

        } finally {

            if (!committed) {
                installer.abandonSession(id);
            }

            file.delete();
        }

        runOnUiThread(() -> {

            status.setText(
                "Payload verified.\nConfirm Android installation."
            );

            apply.setEnabled(true);
        });
    }
}


