import android.media.*;
import android.os.Looper;
import java.lang.reflect.Method;
import java.util.*;
public class AudioRouteProbe {
 static final int RATE=48000, SECONDS=3;
 static boolean audible=false;
 static String dev(AudioDeviceInfo d){return d==null?"null":d.getId()+"/"+d.getType()+"/"+d.getProductName();}
 static AudioTrack track(AudioDeviceInfo d,int hz,int usage) {
  short[] pcm=new short[RATE*SECONDS];
  for(int i=0;i<pcm.length;i++){
   double fade=Math.min(1.0,Math.min(i,pcm.length-1-i)/960.0);
   pcm[i]=(short)((audible?1800:0)*fade*Math.sin(2*Math.PI*hz*i/RATE));
  }
  AudioTrack t=new AudioTrack.Builder()
   .setAudioAttributes(new AudioAttributes.Builder().setUsage(usage).setContentType(AudioAttributes.CONTENT_TYPE_MUSIC).build())
   .setAudioFormat(new AudioFormat.Builder().setSampleRate(RATE).setEncoding(AudioFormat.ENCODING_PCM_16BIT).setChannelMask(AudioFormat.CHANNEL_OUT_MONO).build())
   .setTransferMode(AudioTrack.MODE_STATIC).setBufferSizeInBytes(pcm.length*2).build();
  try{
   int written=t.write(pcm,0,pcm.length);
   System.out.println("hz="+hz+" preferred="+dev(d)+" accepted="+t.setPreferredDevice(d)+" written="+written+" state="+t.getState());
   if(written!=pcm.length)throw new IllegalStateException("short write "+written);
   return t;
  }catch(Throwable e){t.release();throw e;}
 }
 static void run(String label,AudioDeviceInfo[] devices,int[] hz,int[] usage) throws Exception{
  System.out.println("TEST "+label);
  ArrayList<AudioTrack> tracks=new ArrayList<>();
  try{
   for(int i=0;i<hz.length;i++)tracks.add(track(devices[i],hz[i],usage[i]));
   for(AudioTrack t:tracks)t.play();
   for(int k=0;k<2;k++){
    Thread.sleep(k==0?500:1000);
    for(int i=0;i<tracks.size();i++){
     AudioTrack t=tracks.get(i);
     ArrayList<String> routes=new ArrayList<>();
     for(AudioDeviceInfo d:t.getRoutedDevices())routes.add(dev(d));
     System.out.println("hz="+hz[i]+" routes="+routes+" head="+t.getPlaybackHeadPosition()+" playState="+t.getPlayState());
    }
   }
   Thread.sleep(1600);
  }finally{for(AudioTrack t:tracks){try{t.stop();}catch(Exception ignored){}t.release();}}
  Thread.sleep(1300);
 }
 public static void main(String[] args)throws Exception{
  Looper.prepare();
  Method m=AudioManager.class.getDeclaredMethod("getDevicesStatic",int.class);
  AudioDeviceInfo speaker=null,headset=null;
  for(AudioDeviceInfo d:(AudioDeviceInfo[])m.invoke(null,AudioManager.GET_DEVICES_OUTPUTS)){
   System.out.println("device="+dev(d));
   if(d.getType()==AudioDeviceInfo.TYPE_BUILTIN_SPEAKER)speaker=d;
   if(d.getType()==AudioDeviceInfo.TYPE_USB_HEADSET||d.getType()==AudioDeviceInfo.TYPE_WIRED_HEADPHONES||d.getType()==AudioDeviceInfo.TYPE_WIRED_HEADSET)headset=d;
  }
  if(speaker==null||headset==null)throw new IllegalStateException("Missing output");
  int media=AudioAttributes.USAGE_MEDIA;
  audible=Arrays.asList(args).contains("--audible");
  if(Arrays.asList(args).contains("--strategies")){
   run("reverse media order",new AudioDeviceInfo[]{headset,speaker},new int[]{880,440},new int[]{media,media});
   run("alarm speaker + media headset",new AudioDeviceInfo[]{speaker,headset},new int[]{440,880},new int[]{AudioAttributes.USAGE_ALARM,media});
   run("voice speaker + media headset",new AudioDeviceInfo[]{speaker,headset},new int[]{440,880},new int[]{AudioAttributes.USAGE_VOICE_COMMUNICATION,media});
  } else {
   run("A speaker",new AudioDeviceInfo[]{speaker},new int[]{440},new int[]{media});
   run("B headset",new AudioDeviceInfo[]{headset},new int[]{880},new int[]{media});
   run("C simultaneous",new AudioDeviceInfo[]{speaker,headset},new int[]{440,880},new int[]{media,media});
  }
  System.exit(0);
 }
}
