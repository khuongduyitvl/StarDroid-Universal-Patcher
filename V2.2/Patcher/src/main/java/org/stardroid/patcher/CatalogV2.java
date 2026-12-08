package org.stardroid.patcher;
import android.app.Activity;
import java.io.*;
import java.net.*;
import java.security.*;
import java.security.spec.X509EncodedKeySpec;
import org.json.JSONObject;
final class CatalogV2 {
 static final String PIN="0dca915ecd7561c5edd11c6e269c2dd20e13e1973481b36f88f30d5e6021d440";
 static String hex(byte[] a) { StringBuilder b=new StringBuilder(); for(byte x:a)b.append(String.format(java.util.Locale.ROOT,"%02x",x&255));return b.toString(); }
 static InputStream open(Activity a,String base,String name) throws Exception {
  if(base.isEmpty()) return a.getAssets().open("catalog/"+name);
  URL u=new URL(base+(base.endsWith("/")?"":"/")+name);
  if(!"https".equals(u.getProtocol()) || u.getUserInfo()!=null || u.getQuery()!=null || u.getRef()!=null) throw new IOException("HTTPS folder URL required");
  javax.net.ssl.HttpsURLConnection c=(javax.net.ssl.HttpsURLConnection)u.openConnection();
  c.setInstanceFollowRedirects(false); c.setConnectTimeout(15000);c.setReadTimeout(30000);
  if(c.getResponseCode()!=200){c.disconnect();throw new IOException("Catalog server HTTP error");}
  return new FilterInputStream(c.getInputStream()){public void close() throws IOException {try{super.close();}finally{c.disconnect();}}};
 }
 static byte[] read(InputStream in,int max)throws Exception {try(InputStream i=in;ByteArrayOutputStream o=new ByteArrayOutputStream()){byte[] b=new byte[8192];int n;while((n=i.read(b))!=-1){if(o.size()+n>max)throw new IOException("File too large");o.write(b,0,n);}return o.toByteArray();}}
 static JSONObject fetch(Activity a,String base,File file)throws Exception {
  byte[] json=read(open(a,base,"catalog.json"),65536),sig=read(open(a,base,"catalog.sig"),4096);
  PublicKey key=KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(read(a.getAssets().open("catalog/catalog-public.der"),4096)));
  Signature v=Signature.getInstance("SHA256withRSA");v.initVerify(key);v.update(json);if(!v.verify(sig))throw new IOException("Invalid catalog signature");
  JSONObject c=new JSONObject(new String(json,java.nio.charset.StandardCharsets.UTF_8));
  long size=c.getLong("size"),seq=c.getLong("sequence");String name=c.getString("file"),hash=c.getString("sha256");
  if(c.getInt("schema")!=1 || seq<1 || seq<a.getPreferences(0).getLong("sequence",0) || !"org.openbw.androidtest".equals(c.getString("packageName")) || !PIN.equalsIgnoreCase(c.getString("signerSha256")) || !name.matches("[A-Za-z0-9_-][A-Za-z0-9_.-]*\\.apk") || !hash.matches("[0-9a-fA-F]{64}") || size<1 || size>536870912L)throw new IOException("Unsupported catalog");
  MessageDigest d=MessageDigest.getInstance("SHA-256");long total=0;
  try(InputStream in=open(a,base,name);OutputStream out=new FileOutputStream(file)){byte[] b=new byte[65536];int n;while((n=in.read(b))!=-1){total+=n;if(total>size)throw new IOException("APK exceeds signed size");d.update(b,0,n);out.write(b,0,n);}}catch(Exception e){file.delete();throw e;}
  if(total!=size || !hex(d.digest()).equalsIgnoreCase(hash)){file.delete();throw new IOException("APK hash or size mismatch");}return c;
 }
}
