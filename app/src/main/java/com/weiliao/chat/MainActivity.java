package com.weiliao.chat;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {
    final int green = Color.rgb(7,193,96), bg = 0xfff5f5f5, ink = 0xff191919, muted = 0xff999999;
    LinearLayout root, content, nav;
    String page = "微信";
    String activeChat = "";
    EditText composer;

    int dp(float n) { return (int)(n * getResources().getDisplayMetrics().density + .5f); }
    GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable(); d.setColor(color); d.setCornerRadius(dp(radius)); return d;
    }
    TextView text(String s, int size, int color) {
        TextView v = new TextView(this); v.setText(s); v.setTextSize(size); v.setTextColor(color);
        v.setGravity(Gravity.CENTER_VERTICAL); return v;
    }
    LinearLayout vertical() { LinearLayout l = new LinearLayout(this); l.setOrientation(1); return l; }
    LinearLayout horizontal() { LinearLayout l = new LinearLayout(this); l.setOrientation(0); l.setGravity(Gravity.CENTER_VERTICAL); return l; }

    @Override public void onCreate(Bundle b) { super.onCreate(b); getWindow().setStatusBarColor(Color.WHITE); getWindow().setNavigationBarColor(Color.WHITE); getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR); render(); }

    void render() {
        root = vertical(); root.setBackgroundColor(bg); setContentView(root);
        if (activeChat.length() > 0) { chatScreen(); return; }
        LinearLayout header = horizontal(); header.setPadding(dp(16),0,dp(16),0); header.setBackgroundColor(Color.WHITE);
        TextView title = text(page,21,ink); title.setTypeface(null,Typeface.BOLD); header.addView(title,new LinearLayout.LayoutParams(0,dp(54),1));
        TextView search = text("⌕",30,ink); search.setGravity(Gravity.CENTER); header.addView(search,new LinearLayout.LayoutParams(dp(42),dp(54)));
        TextView add = text("＋",28,ink); add.setGravity(Gravity.CENTER); header.addView(add,new LinearLayout.LayoutParams(dp(38),dp(54)));
        root.addView(header);
        content = vertical(); root.addView(content,new LinearLayout.LayoutParams(-1,0,1));
        if(page.equals("微信")) messages();
        else if(page.equals("通讯录")) contacts();
        else if(page.equals("发现")) discover();
        else profile();
        bottomNav();
    }
    void bottomNav() {
        nav = horizontal(); nav.setBackgroundColor(Color.WHITE);
        String[] names={"微信","通讯录","发现","我"}; String[] icons={"●","♙","◎","◉"};
        for(int i=0;i<4;i++){ final String p=names[i]; LinearLayout cell=vertical(); cell.setGravity(Gravity.CENTER);
            TextView ic=text(icons[i],22,page.equals(p)?green:0xff666666); ic.setGravity(Gravity.CENTER);
            TextView label=text(p,11,page.equals(p)?green:0xff666666); label.setGravity(Gravity.CENTER);
            cell.addView(ic); cell.addView(label); cell.setOnClickListener(v->{page=p;activeChat="";render();});
            nav.addView(cell,new LinearLayout.LayoutParams(0,dp(55),1)); }
        root.addView(nav);
    }
    void avatar(LinearLayout row,String initials,int color) {
        TextView a=text(initials,17,Color.WHITE); a.setGravity(Gravity.CENTER); a.setTypeface(null,Typeface.BOLD); a.setBackground(shape(color,8));
        row.addView(a,new LinearLayout.LayoutParams(dp(49),dp(49)));
    }
    void messages() {
        String[][] data={{"林同学","晚上一起吃饭吗？","23:18","林"},{"家人群","妈妈：[照片]","昨天","家"},{"产品讨论组","明天会议改到十点","昨天","产"},{"周先生","收到，谢谢！","星期二","周"},{"文件传输助手","图片和文件","星期一","传"},{"微信支付","微信支付凭证","星期日","¥"}};
        int[] colors={0xff69b7a2,0xffd6a36a,0xff7299c7,0xff8b9bb4,0xff7da8a1,0xff4eaa83};
        for(int i=0;i<data.length;i++){ final String who=data[i][0]; LinearLayout row=horizontal(); row.setPadding(dp(14),dp(10),dp(14),dp(10)); avatar(row,data[i][3],colors[i]);
            LinearLayout mid=vertical(); mid.setPadding(dp(11),0,0,0);
            TextView name=text(who,16,ink); TextView msg=text(data[i][1],13,muted);
            mid.addView(name); mid.addView(msg); row.addView(mid,new LinearLayout.LayoutParams(0,dp(51),1));
            TextView time=text(data[i][2],11,muted); time.setGravity(Gravity.TOP|Gravity.RIGHT); row.addView(time);
            row.setOnClickListener(v->{activeChat=who;render();}); content.addView(row);
            View line=new View(this); line.setBackgroundColor(0xffeeeeee); LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,dp(1)); lp.leftMargin=dp(74); content.addView(line,lp);
        }
    }
    void section(String s) { TextView h=text(s,13,muted); h.setPadding(dp(16),dp(13),0,dp(7)); content.addView(h); }
    void contact(String name,String detail,String initials,int color) {
        LinearLayout r=horizontal(); r.setPadding(dp(16),dp(9),dp(16),dp(9)); avatar(r,initials,color);
        TextView n=text(name,16,ink); n.setPadding(dp(12),0,0,0); r.addView(n); content.addView(r);
        View line=new View(this); line.setBackgroundColor(0xffeeeeee); content.addView(line,new LinearLayout.LayoutParams(-1,dp(1)));
    }
    void contacts() {
        contact("新的朋友","", "＋",0xffe9a04b); contact("群聊","","群",0xff69a7cf); contact("标签","","标",0xff79b99b); contact("公众号","","公",0xff65b68a);
        section("星标朋友"); contact("林同学","","林",0xff69b7a2); section("联系人"); contact("周先生","","周",0xff8b9bb4); contact("陈小姐","","陈",0xffd6a36a);
    }
    void discover() {
        discoverRow("◎","朋友圈",""); discoverRow("⌁","视频号",""); section("");
        discoverRow("▣","扫一扫",""); discoverRow("◇","摇一摇",""); section("");
        discoverRow("♫","听一听",""); discoverRow("☷","看一看",""); section("");
        discoverRow("⌖","搜一搜",""); section(""); discoverRow("◈","小程序","");
    }
    void discoverRow(String icon,String title,String sub) {
        LinearLayout r=horizontal(); r.setPadding(dp(17),dp(13),dp(16),dp(13)); r.setBackgroundColor(Color.WHITE);
        TextView i=text(icon,22,0xff4b9b78); r.addView(i,new LinearLayout.LayoutParams(dp(42),dp(30)));
        TextView t=text(title,16,ink); r.addView(t,new LinearLayout.LayoutParams(0,dp(30),1));
        TextView arrow=text("›",24,0xffbbbbbb); r.addView(arrow); content.addView(r);
        View line=new View(this); line.setBackgroundColor(0xffeeeeee); content.addView(line,new LinearLayout.LayoutParams(-1,dp(1)));
    }
    void profile() {
        LinearLayout p=horizontal(); p.setPadding(dp(20),dp(28),dp(20),dp(28)); p.setBackgroundColor(Color.WHITE);
        TextView av=text("微",25,Color.WHITE); av.setGravity(Gravity.CENTER); av.setBackground(shape(0xff70a99a,10)); p.addView(av,new LinearLayout.LayoutParams(dp(66),dp(66)));
        LinearLayout info=vertical(); info.setPadding(dp(16),0,0,0); TextView nm=text("微聊用户",20,ink); nm.setTypeface(null,Typeface.BOLD); info.addView(nm); info.addView(text("微信号：weiliao001",13,muted)); p.addView(info); content.addView(p);
        section(""); discoverRow("▣","服务",""); discoverRow("☆","收藏",""); discoverRow("▧","朋友圈",""); discoverRow("♧","卡包",""); section(""); discoverRow("⚙","设置","");
    }
    void chatScreen() {
        LinearLayout header=horizontal(); header.setPadding(dp(12),0,dp(12),0); header.setBackgroundColor(Color.WHITE);
        TextView back=text("‹",32,ink); back.setGravity(Gravity.CENTER); header.addView(back,new LinearLayout.LayoutParams(dp(35),dp(52))); back.setOnClickListener(v->{activeChat="";render();});
        TextView title=text(activeChat,18,ink); title.setTypeface(null,Typeface.BOLD); title.setGravity(Gravity.CENTER); header.addView(title,new LinearLayout.LayoutParams(0,dp(52),1));
        TextView more=text("···",24,ink); more.setGravity(Gravity.CENTER); header.addView(more,new LinearLayout.LayoutParams(dp(35),dp(52))); root.addView(header);
        LinearLayout messages=vertical(); messages.setPadding(dp(12),dp(18),dp(12),dp(12)); messages.setBackgroundColor(0xffededed);
        root.addView(messages,new LinearLayout.LayoutParams(-1,0,1));
        TextView tip=text("以下是聊天演示内容",12,muted); tip.setGravity(Gravity.CENTER); messages.addView(tip,new LinearLayout.LayoutParams(-1,dp(35)));
        addBubble(messages,"你好！欢迎使用微聊。",false); addBubble(messages,"这是一个微信风格的聊天界面。",false);
        LinearLayout bar=horizontal(); bar.setPadding(dp(8),dp(6),dp(8),dp(6)); bar.setBackgroundColor(0xfff7f7f7);
        composer=new EditText(this); composer.setSingleLine(true); composer.setTextSize(15); composer.setHint("输入消息…"); composer.setPadding(dp(12),0,dp(12),0); composer.setBackground(shape(Color.WHITE,7));
        bar.addView(composer,new LinearLayout.LayoutParams(0,dp(42),1));
        Button send=new Button(this); send.setText("发送"); send.setTextColor(Color.WHITE); send.setTextSize(14); send.setAllCaps(false); send.setBackground(shape(green,7)); LinearLayout.LayoutParams sp=new LinearLayout.LayoutParams(dp(62),dp(42)); sp.leftMargin=dp(8); bar.addView(send,sp);
        send.setOnClickListener(v->{String s=composer.getText().toString().trim(); if(!s.isEmpty()){addBubble(messages,s,true);composer.setText("");}});
        root.addView(bar);
    }
    void addBubble(LinearLayout parent,String value,boolean mine) {
        LinearLayout row=horizontal(); row.setGravity(mine?Gravity.RIGHT:Gravity.LEFT); row.setPadding(0,dp(6),0,dp(6));
        TextView b=text(value,15,ink); b.setPadding(dp(12),dp(10),dp(12),dp(10)); b.setMaxWidth(getResources().getDisplayMetrics().widthPixels*3/4); b.setBackground(shape(mine?0xff95ec69:Color.WHITE,7)); row.addView(b); parent.addView(row);
    }
}
