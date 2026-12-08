package org.stardroid.patcher;

import android.content.*;
import android.content.pm.PackageInstaller;
import android.widget.Toast;

public final class InstallReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {

        int status = intent.getIntExtra(
            PackageInstaller.EXTRA_STATUS,
            PackageInstaller.STATUS_FAILURE
        );

        if (status == PackageInstaller.STATUS_PENDING_USER_ACTION) {

            Intent confirmation = intent.getParcelableExtra(
                Intent.EXTRA_INTENT
            );

            if (confirmation != null) {
                confirmation.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                context.startActivity(confirmation);
            }

        } else {

            String message =
                status == PackageInstaller.STATUS_SUCCESS
                ? "StarDroid installed successfully."
                : "Installation failed: " +
                  intent.getStringExtra(
                      PackageInstaller.EXTRA_STATUS_MESSAGE
                  );

            Toast.makeText(
                context, message, Toast.LENGTH_LONG
            ).show();
        }
    }
}
