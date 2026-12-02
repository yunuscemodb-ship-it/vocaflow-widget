package com.vocaflow.widget;
import android.content.*; import android.speech.tts.*; import java.util.*;
public class SpeakReceiver extends BroadcastReceiver { public void onReceive(Context c,Intent i){final String w=i.getStringExtra("word"); final PendingResult r=goAsync(); final TextToSpeech[] t={null}; t[0]=new TextToSpeech(c,s->{if(s==TextToSpeech.SUCCESS){t[0].setLanguage(Locale.US);t[0].speak(w,TextToSpeech.QUEUE_FLUSH,null,"vf-word");} if(t[0]!=null)t[0].shutdown(); r.finish();});} }
