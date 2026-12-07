package com.cyberarmy.cybershooter;

import android.app.Activity;
import android.os.Bundle;
import android.view.*;
import android.graphics.*;
import android.content.*;
import android.media.*;
import android.content.SharedPreferences;
import java.util.*;

public class MainActivity extends Activity {
    GameView game;
    @Override public void onCreate(Bundle b){ super.onCreate(b); getWindow().getDecorView().setSystemUiVisibility(5894|1024|512); game=new GameView(this); setContentView(game); }
    @Override protected void onPause(){ super.onPause(); game.pause(); }
    @Override protected void onResume(){ super.onResume(); game.resume(); }

    class GameView extends View {
        Paint p=new Paint(3); Canvas c; int level=1, gun=0, hp=100; int score=0, kills=0;
        float cyberX=180, cyberY=0, enemyX=0, enemyY=0, bulletX=0, bulletY=0;
        boolean bullet=false, enemyAlive=true, gameOver=false, paused=false;
        long last=System.currentTimeMillis(), lastShot=0; Random rnd=new Random();
        String[] foes={"UBA","haruskid","m kauji","iB don","Haja"};
        int[] colors={Color.rgb(240,70,70),Color.rgb(255,160,20),Color.rgb(180,80,255),Color.rgb(40,210,210),Color.rgb(255,80,150)};
        String[] guns={"PISTOL","RIFLE","LASER","SHOTGUN"};
        int[] damage={20,30,45,55}; int[] rate={550,260,170,650};
        SharedPreferences pref;
        GameView(Context x){super(x); pref=getSharedPreferences("cyber",0); level=pref.getInt("level",1); gun=pref.getInt("gun",0); setFocusable(true);}
        void pause(){paused=true;} void resume(){paused=false; last=System.currentTimeMillis(); invalidate();}
        void setColor(int color){p.setColor(color);p.setStyle(Paint.Style.FILL);}
        void text(String s,float x,float y,float size,int color){setColor(color);p.setTypeface(Typeface.create("sans-serif-condensed",Typeface.BOLD));p.setTextSize(size);c.drawText(s,x,y,p);}
        void stick(float x,float y,int color,boolean player){
            setColor(color); p.setStrokeWidth(7);p.setStrokeCap(Paint.Cap.ROUND);
            c.drawCircle(x,y-34,13,p); c.drawLine(x,y-20,x,y+25,p);
            c.drawLine(x,y-5,x-19,y+10,p);c.drawLine(x,y-5,x+20,y+7,p);
            c.drawLine(x,y+25,x-16,y+52,p);c.drawLine(x,y+25,x+17,y+52,p);
            if(player){c.drawLine(x+4,y-2,x+38,y-9,p); c.drawLine(x+38,y-9,x+54,y-9,p);}
        }
        @Override protected void onDraw(Canvas canvas){
            c=canvas; float w=getWidth(),h=getHeight(); cyberY=h*.68f;
            c.drawColor(Color.rgb(10,15,30));
            // neon horizon and platform
            setColor(Color.rgb(24,34,57));c.drawRect(0,h*.78f,w,h,p);
            setColor(Color.rgb(38,220,220));p.setStrokeWidth(2);c.drawLine(0,h*.78f,w,h*.78f,p);
            for(int i=0;i<12;i++){setColor(Color.rgb(22,40,62));c.drawLine(i*w/12,h*.78f,(i*w/12)-100,h,p);}
            text("CYBER SHOOTER",25,40,28,Color.CYAN);text("LEVEL "+level+" / 100",25,72,19,Color.WHITE);
            text("GUN: "+guns[gun]+"  |  HP "+hp+"  |  SCORE "+score,25,100,17,Color.WHITE);
            text("Enemy: "+foes[(level-1)%5],w-260,40,21,colors[(level-1)%5]);
            stick(cyberX,cyberY,Color.CYAN,true);
            if(enemyAlive){ if(enemyX==0)enemyX=w-170; enemyY=h*.68f; stick(enemyX,enemyY,colors[(level-1)%5],false); }
            if(bullet){setColor(Color.YELLOW);p.setStrokeWidth(5);c.drawLine(bulletX,bulletY,bulletX+28,bulletY,p);}
            text("MOVE ◀ / ▶     FIRE     SWITCH GUN",w*.33f,h-22,18,Color.LTGRAY);
            // touch pads
            button(35,h-100,100,h-25,"◀");button(125,h-100,190,h-25,"▶");button(w-220,h-100,w-120,h-25,"FIRE");button(w-110,h-100,w-20,h-25,"GUN");
            if(gameOver){overlay("YOU WERE HIT","Tap to restart level");}
            if(level>100){overlay("CAMPAIGN CLEARED","CYBERARMY®");}
            if(!paused) update();
            postInvalidateDelayed(33);
        }
        void button(float l,float t,float r,float b,String s){p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(3);p.setColor(Color.argb(190,80,220,230));c.drawRoundRect(l,t,r,b,14,14,p);p.setStyle(Paint.Style.FILL);text(s,l+18,t+48,22,Color.WHITE);}
        void overlay(String a,String b){setColor(Color.argb(210,0,0,0));c.drawRect(0,0,getWidth(),getHeight(),p);text(a,getWidth()/2-150,getHeight()/2-10,32,Color.WHITE);text(b,getWidth()/2-130,getHeight()/2+35,20,Color.CYAN);}
        void update(){
            long now=System.currentTimeMillis(); float dt=Math.min(.05f,(now-last)/1000f);last=now;
            if(enemyAlive){float direction=cyberX<enemyX?-1:1; enemyX+=direction* (28+level*1.5f)*dt; if(Math.abs(enemyX-cyberX)<55){hp-=1;if(hp<=0)gameOver=true;}}
            if(bullet&&enemyAlive){bulletX+=620*dt;if(bulletX>=enemyX-20){enemyAlive=false;bullet=false;kills++;score+=level*100;}}
            if(!enemyAlive){ if(level<100){level++;pref.edit().putInt("level",level).apply();} else level=101; enemyAlive=true;enemyX=getWidth()-120; hp=Math.min(100,hp+8); }
        }
        void fire(){long n=System.currentTimeMillis();if(n-lastShot<rate[gun])return;lastShot=n;bullet=true;bulletX=cyberX+55;bulletY=cyberY-10;}
        @Override public boolean onTouchEvent(android.view.MotionEvent e){
            if(e.getAction()!=MotionEvent.ACTION_DOWN)return true;float x=e.getX(),y=e.getY(),w=getWidth(),h=getHeight();
            if(gameOver){gameOver=false;hp=100;level=Math.max(1,level);enemyAlive=true;enemyX=w-150;invalidate();return true;}
            if(y>h-110){if(x<115)cyberX=Math.max(60,cyberX-65);else if(x<210)cyberX=Math.min(w*.55f,cyberX+65);else if(x>w-120){gun=(gun+1)%guns.length;pref.edit().putInt("gun",gun).apply();}else fire();}
            else if(x>w*.55f)fire();
            invalidate();return true;
        }
    }
  }
