package mx.eventosdigitales.studio;

import android.Manifest;
import android.app.*;
import android.content.*;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.net.Uri;
import android.os.*;
import android.provider.Settings;
import android.webkit.*;
import android.widget.*;
import android.view.*;
import com.google.firebase.messaging.FirebaseMessaging;

public class MainActivity extends Activity {
    static final String HOME="https://eventos-digitales-mx.pages.dev/";
    WebView web;
    @Override public void onCreate(Bundle saved) {
        super.onCreate(saved);
        getWindow().setStatusBarColor(Color.rgb(22,9,32)); getWindow().setNavigationBarColor(Color.rgb(22,9,32));
        StudioMessagingService.channel(this);
        LinearLayout root=new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL); root.setBackgroundColor(0xff160920);
        LinearLayout bar=new LinearLayout(this); bar.setGravity(Gravity.CENTER_VERTICAL); bar.setPadding(dp(12),dp(4),dp(8),dp(4));
        TextView title=new TextView(this); title.setText("Eventos Digitales\nStudio"); title.setTextColor(0xfff7eafd); title.setTextSize(17); title.setTypeface(null,1); bar.addView(title,new LinearLayout.LayoutParams(0,-2,1));
        Button refresh=new Button(this); refresh.setText("Actualizar"); refresh.setAllCaps(false); refresh.setOnClickListener(v->web.reload()); bar.addView(refresh);
        Button menu=new Button(this); menu.setText("⋮"); menu.setContentDescription("Ajustes de la aplicación"); menu.setOnClickListener(v->options()); bar.addView(menu,new LinearLayout.LayoutParams(dp(48),-2)); root.addView(bar);
        web=new WebView(this); web.setBackgroundColor(0xff160920); WebSettings s=web.getSettings(); s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true); s.setAllowFileAccess(false); s.setAllowContentAccess(false); s.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);
        web.setWebViewClient(new WebViewClient(){ @Override public boolean shouldOverrideUrlLoading(WebView view,WebResourceRequest req){if(!req.isForMainFrame())return false; Uri u=req.getUrl(); if("https".equals(u.getScheme())&&"eventos-digitales-mx.pages.dev".equals(u.getHost())&&u.getPort()==-1)return false; external(u); return true; }});
        web.setDownloadListener((url,agent,disposition,mime,len)->new AlertDialog.Builder(this).setTitle("Descargar expediente").setMessage("Abre el panel en tu navegador e inicia sesión para descargar el ZIP o PDF.").setPositiveButton("Abrir navegador",(d,w)->external(Uri.parse(HOME))).setNegativeButton("Cancelar",null).show());
        root.addView(web,new LinearLayout.LayoutParams(-1,0,1)); setContentView(root);
        if(saved==null)web.loadUrl(HOME);else web.restoreState(saved);
        if(Build.VERSION.SDK_INT>=33&&checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)!=PackageManager.PERMISSION_GRANTED)requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS},101);
    }
    int dp(int n){return Math.round(n*getResources().getDisplayMetrics().density);}
    void external(Uri uri){String scheme=uri.getScheme();if(!"https".equals(scheme)&&!"whatsapp".equals(scheme))return;try{startActivity(new Intent(Intent.ACTION_VIEW,uri));}catch(Exception ex){Toast.makeText(this,"No se pudo abrir el enlace",Toast.LENGTH_LONG).show();}}
    void options(){new AlertDialog.Builder(this).setTitle("Eventos Digitales Studio").setItems(new String[]{"Copiar identificador de notificaciones","Permisos de notificación","Abrir panel en navegador","Volver al inicio del panel"},(d,i)->{if(i==0)token();else if(i==1){Intent in=new Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS).putExtra(Settings.EXTRA_APP_PACKAGE,getPackageName());if(Build.VERSION.SDK_INT<26)in=new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS,Uri.parse("package:"+getPackageName()));startActivity(in);}else if(i==2)external(Uri.parse(HOME));else web.loadUrl(HOME);}).show();}
    void token(){FirebaseMessaging.getInstance().getToken().addOnCompleteListener(this,t->{if(!t.isSuccessful()||t.getResult()==null){new AlertDialog.Builder(this).setMessage("No se obtuvo el identificador. Verifica internet y Google Play Services e inténtalo nuevamente.").setPositiveButton("Aceptar",null).show();return;}String key=t.getResult();new AlertDialog.Builder(this).setTitle("Identificador del dispositivo").setMessage("Cópialo en Cloudflare como secreto FCM_DEVICE_TOKEN. No lo publiques.").setPositiveButton("Copiar",(d,w)->{((ClipboardManager)getSystemService(CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("FCM_DEVICE_TOKEN",key));Toast.makeText(this,"Identificador copiado",Toast.LENGTH_SHORT).show();}).setNegativeButton("Cerrar",null).show();});}
    @Override protected void onNewIntent(Intent i){super.onNewIntent(i);setIntent(i);if(web!=null)web.loadUrl(HOME);}
    @Override protected void onSaveInstanceState(Bundle b){super.onSaveInstanceState(b);web.saveState(b);}
    @Override public void onBackPressed(){if(web.canGoBack())web.goBack();else super.onBackPressed();}
}
