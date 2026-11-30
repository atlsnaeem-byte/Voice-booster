package com.example.voicebooster;
import android.app.Activity;
import android.os.Bundle;
import android.media.audiofx.LoudnessEnhancer;
import android.widget.*;
import android.content.Intent;
import android.provider.Settings;
public class MainActivity extends Activity {
 LoudnessEnhancer effect; TextView status; boolean enabled=false;
 void stop(){if(effect!=null){try{effect.setEnabled(false);effect.release();}catch(Exception ignored){}effect=null;} enabled=false;}
 @Override public void onCreate(Bundle b){super.onCreate(b);
 LinearLayout root=new LinearLayout(this);root.setOrientation(1);root.setPadding(35,55,35,35);
 TextView title=new TextView(this);title.setText("Voice Booster (experimental)");title.setTextSize(24);root.addView(title);
 TextView info=new TextView(this);info.setText("Android may prevent boosting ChatGPT or other apps. Start low to avoid distortion or hearing damage.");root.addView(info);
 status=new TextView(this);status.setText("Boost OFF");root.addView(status);
 SeekBar level=new SeekBar(this);level.setMax(100);level.setProgress(10);root.addView(level);
 Button button=new Button(this);button.setText("Enable boost");root.addView(button);
 button.setOnClickListener(v->{if(enabled){stop();status.setText("Boost OFF");button.setText("Enable boost");return;}
 try{effect=new LoudnessEnhancer(0);effect.setTargetGain(level.getProgress()*15);effect.setEnabled(true);enabled=true;status.setText("Boost requested (not guaranteed)");button.setText("Disable boost");}
 catch(Exception e){stop();status.setText("Output boost unsupported on this device");}});
 level.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(){
 public void onProgressChanged(SeekBar s,int p,boolean u){if(enabled&&effect!=null){try{effect.setTargetGain(p*15);}catch(Exception e){status.setText("Boost adjustment failed");}}}
 public void onStartTrackingTouch(SeekBar s){} public void onStopTrackingTouch(SeekBar s){}
 });
 Button settings=new Button(this);settings.setText("Sound settings");root.addView(settings);
 settings.setOnClickListener(v->startActivity(new Intent(Settings.ACTION_SOUND_SETTINGS)));
 setContentView(root);
 }
 @Override protected void onDestroy(){stop();super.onDestroy();}
}