package com.zayro.air;
import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.widget.*;
public class MainActivity extends Activity {
 @Override public void onCreate(Bundle state){super.onCreate(state); LinearLayout layout=new LinearLayout(this);layout.setOrientation(1);layout.setPadding(32,64,32,32);TextView title=new TextView(this);title.setText("ZAYRO AIR");title.setTextSize(32);layout.addView(title);EditText address=new EditText(this);address.setHint("https://your-server.example");address.setInputType(17);layout.addView(address);Button connect=new Button(this);connect.setText("اتصال آمن");layout.addView(connect);connect.setOnClickListener(v->{Uri uri=Uri.parse(address.getText().toString().trim());if(!"https".equalsIgnoreCase(uri.getScheme())||uri.getHost()==null||uri.getUserInfo()!=null){address.setError("HTTPS required");return;}try{startActivity(new Intent(Intent.ACTION_VIEW,uri));}catch(Exception e){Toast.makeText(this,"Browser unavailable",Toast.LENGTH_LONG).show();}});setContentView(layout);}
}