package com.food.recipes.joniped;

import android.animation.*;
import android.app.*;
import android.content.*;
import android.content.res.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.media.*;
import android.net.*;
import android.os.*;
import android.text.*;
import android.text.style.*;
import android.util.*;
import android.view.*;
import android.view.View.*;
import android.view.animation.*;
import android.webkit.*;
import android.widget.*;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;
import java.io.*;
import java.text.*;
import java.util.*;
import java.util.regex.*;
import org.json.*;

public class NigerianSoupActivity extends AppCompatActivity {
	
	private String fontName = "";
	private String typeace = "";
	
	private LinearLayout linear1;
	private ScrollView vscroll1;
	private AdView adview1;
	private LinearLayout ln_1;
	private ImageView imageview1;
	private TextView textview1;
	private LinearLayout linear2;
	private LinearLayout local_dishes;
	private LinearLayout linear26;
	private LinearLayout linear32;
	private LinearLayout linear38;
	private LinearLayout linear44;
	private LinearLayout linear50;
	private LinearLayout linear56;
	private LinearLayout linear62;
	private LinearLayout linear68;
	private LinearLayout linear80;
	private LinearLayout linear74;
	private LinearLayout linear86;
	private LinearLayout local_niaja_dish;
	private LinearLayout linear10;
	private LinearLayout naija_soup;
	private ImageView imageview2;
	private LinearLayout linear22;
	private TextView ld;
	private ImageView imageview3;
	private LinearLayout linear25;
	private TextView ns;
	private LinearLayout linear27;
	private LinearLayout linear28;
	private LinearLayout linear29;
	private ImageView imageview4;
	private LinearLayout linear30;
	private TextView textview2;
	private ImageView imageview5;
	private LinearLayout linear31;
	private TextView textview3;
	private LinearLayout linear33;
	private LinearLayout linear34;
	private LinearLayout linear35;
	private ImageView imageview6;
	private LinearLayout linear36;
	private TextView textview4;
	private ImageView imageview7;
	private LinearLayout linear37;
	private TextView textview5;
	private LinearLayout linear39;
	private LinearLayout linear40;
	private LinearLayout linear41;
	private ImageView imageview8;
	private LinearLayout linear42;
	private TextView textview6;
	private ImageView imageview9;
	private LinearLayout linear43;
	private TextView textview7;
	private LinearLayout linear45;
	private LinearLayout linear46;
	private LinearLayout linear47;
	private ImageView imageview10;
	private LinearLayout linear48;
	private TextView textview8;
	private ImageView imageview11;
	private LinearLayout linear49;
	private TextView textview9;
	private LinearLayout linear51;
	private LinearLayout linear52;
	private LinearLayout linear53;
	private ImageView imageview12;
	private LinearLayout linear54;
	private TextView textview10;
	private ImageView imageview13;
	private LinearLayout linear55;
	private TextView textview11;
	private LinearLayout linear57;
	private LinearLayout linear58;
	private LinearLayout linear59;
	private ImageView imageview14;
	private LinearLayout linear60;
	private TextView textview12;
	private ImageView imageview15;
	private LinearLayout linear61;
	private TextView textview13;
	private LinearLayout linear63;
	private LinearLayout linear64;
	private LinearLayout linear65;
	private ImageView imageview16;
	private LinearLayout linear66;
	private TextView textview14;
	private ImageView imageview17;
	private LinearLayout linear67;
	private TextView textview15;
	private LinearLayout linear69;
	private LinearLayout linear70;
	private LinearLayout linear71;
	private ImageView imageview18;
	private LinearLayout linear72;
	private TextView textview16;
	private ImageView imageview19;
	private LinearLayout linear73;
	private TextView textview17;
	private LinearLayout linear81;
	private LinearLayout linear82;
	private LinearLayout linear83;
	private ImageView imageview22;
	private LinearLayout linear84;
	private TextView textview20;
	private ImageView imageview23;
	private LinearLayout linear85;
	private TextView textview21;
	private LinearLayout linear75;
	private LinearLayout linear76;
	private LinearLayout linear77;
	private ImageView imageview20;
	private LinearLayout linear78;
	private TextView textview18;
	private ImageView imageview21;
	private LinearLayout linear79;
	private TextView textview19;
	private LinearLayout linear87;
	private LinearLayout linear88;
	private LinearLayout linear89;
	private ImageView imageview24;
	private LinearLayout linear90;
	private TextView textview22;
	private ImageView imageview25;
	private LinearLayout linear91;
	private TextView textview23;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.nigerian_soup);
		initialize(_savedInstanceState);
		
		// It is causing a noticeable decrease in performance! We recommend you do this in the Application instead here if you know how.
		MobileAds.initialize(this);
		
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear1 = findViewById(R.id.linear1);
		vscroll1 = findViewById(R.id.vscroll1);
		adview1 = findViewById(R.id.adview1);
		ln_1 = findViewById(R.id.ln_1);
		imageview1 = findViewById(R.id.imageview1);
		textview1 = findViewById(R.id.textview1);
		linear2 = findViewById(R.id.linear2);
		local_dishes = findViewById(R.id.local_dishes);
		linear26 = findViewById(R.id.linear26);
		linear32 = findViewById(R.id.linear32);
		linear38 = findViewById(R.id.linear38);
		linear44 = findViewById(R.id.linear44);
		linear50 = findViewById(R.id.linear50);
		linear56 = findViewById(R.id.linear56);
		linear62 = findViewById(R.id.linear62);
		linear68 = findViewById(R.id.linear68);
		linear80 = findViewById(R.id.linear80);
		linear74 = findViewById(R.id.linear74);
		linear86 = findViewById(R.id.linear86);
		local_niaja_dish = findViewById(R.id.local_niaja_dish);
		linear10 = findViewById(R.id.linear10);
		naija_soup = findViewById(R.id.naija_soup);
		imageview2 = findViewById(R.id.imageview2);
		linear22 = findViewById(R.id.linear22);
		ld = findViewById(R.id.ld);
		imageview3 = findViewById(R.id.imageview3);
		linear25 = findViewById(R.id.linear25);
		ns = findViewById(R.id.ns);
		linear27 = findViewById(R.id.linear27);
		linear28 = findViewById(R.id.linear28);
		linear29 = findViewById(R.id.linear29);
		imageview4 = findViewById(R.id.imageview4);
		linear30 = findViewById(R.id.linear30);
		textview2 = findViewById(R.id.textview2);
		imageview5 = findViewById(R.id.imageview5);
		linear31 = findViewById(R.id.linear31);
		textview3 = findViewById(R.id.textview3);
		linear33 = findViewById(R.id.linear33);
		linear34 = findViewById(R.id.linear34);
		linear35 = findViewById(R.id.linear35);
		imageview6 = findViewById(R.id.imageview6);
		linear36 = findViewById(R.id.linear36);
		textview4 = findViewById(R.id.textview4);
		imageview7 = findViewById(R.id.imageview7);
		linear37 = findViewById(R.id.linear37);
		textview5 = findViewById(R.id.textview5);
		linear39 = findViewById(R.id.linear39);
		linear40 = findViewById(R.id.linear40);
		linear41 = findViewById(R.id.linear41);
		imageview8 = findViewById(R.id.imageview8);
		linear42 = findViewById(R.id.linear42);
		textview6 = findViewById(R.id.textview6);
		imageview9 = findViewById(R.id.imageview9);
		linear43 = findViewById(R.id.linear43);
		textview7 = findViewById(R.id.textview7);
		linear45 = findViewById(R.id.linear45);
		linear46 = findViewById(R.id.linear46);
		linear47 = findViewById(R.id.linear47);
		imageview10 = findViewById(R.id.imageview10);
		linear48 = findViewById(R.id.linear48);
		textview8 = findViewById(R.id.textview8);
		imageview11 = findViewById(R.id.imageview11);
		linear49 = findViewById(R.id.linear49);
		textview9 = findViewById(R.id.textview9);
		linear51 = findViewById(R.id.linear51);
		linear52 = findViewById(R.id.linear52);
		linear53 = findViewById(R.id.linear53);
		imageview12 = findViewById(R.id.imageview12);
		linear54 = findViewById(R.id.linear54);
		textview10 = findViewById(R.id.textview10);
		imageview13 = findViewById(R.id.imageview13);
		linear55 = findViewById(R.id.linear55);
		textview11 = findViewById(R.id.textview11);
		linear57 = findViewById(R.id.linear57);
		linear58 = findViewById(R.id.linear58);
		linear59 = findViewById(R.id.linear59);
		imageview14 = findViewById(R.id.imageview14);
		linear60 = findViewById(R.id.linear60);
		textview12 = findViewById(R.id.textview12);
		imageview15 = findViewById(R.id.imageview15);
		linear61 = findViewById(R.id.linear61);
		textview13 = findViewById(R.id.textview13);
		linear63 = findViewById(R.id.linear63);
		linear64 = findViewById(R.id.linear64);
		linear65 = findViewById(R.id.linear65);
		imageview16 = findViewById(R.id.imageview16);
		linear66 = findViewById(R.id.linear66);
		textview14 = findViewById(R.id.textview14);
		imageview17 = findViewById(R.id.imageview17);
		linear67 = findViewById(R.id.linear67);
		textview15 = findViewById(R.id.textview15);
		linear69 = findViewById(R.id.linear69);
		linear70 = findViewById(R.id.linear70);
		linear71 = findViewById(R.id.linear71);
		imageview18 = findViewById(R.id.imageview18);
		linear72 = findViewById(R.id.linear72);
		textview16 = findViewById(R.id.textview16);
		imageview19 = findViewById(R.id.imageview19);
		linear73 = findViewById(R.id.linear73);
		textview17 = findViewById(R.id.textview17);
		linear81 = findViewById(R.id.linear81);
		linear82 = findViewById(R.id.linear82);
		linear83 = findViewById(R.id.linear83);
		imageview22 = findViewById(R.id.imageview22);
		linear84 = findViewById(R.id.linear84);
		textview20 = findViewById(R.id.textview20);
		imageview23 = findViewById(R.id.imageview23);
		linear85 = findViewById(R.id.linear85);
		textview21 = findViewById(R.id.textview21);
		linear75 = findViewById(R.id.linear75);
		linear76 = findViewById(R.id.linear76);
		linear77 = findViewById(R.id.linear77);
		imageview20 = findViewById(R.id.imageview20);
		linear78 = findViewById(R.id.linear78);
		textview18 = findViewById(R.id.textview18);
		imageview21 = findViewById(R.id.imageview21);
		linear79 = findViewById(R.id.linear79);
		textview19 = findViewById(R.id.textview19);
		linear87 = findViewById(R.id.linear87);
		linear88 = findViewById(R.id.linear88);
		linear89 = findViewById(R.id.linear89);
		imageview24 = findViewById(R.id.imageview24);
		linear90 = findViewById(R.id.linear90);
		textview22 = findViewById(R.id.textview22);
		imageview25 = findViewById(R.id.imageview25);
		linear91 = findViewById(R.id.linear91);
		textview23 = findViewById(R.id.textview23);
	}
	
	private void initializeLogic() {
		_changeActivityFont("quicksandbold");
		{
			AdRequest adRequest = new AdRequest.Builder().build();
			adview1.loadAd(adRequest);
		}
	}
	
	@Override
	public void onDestroy() {
		super.onDestroy();
		if (adview1 != null) {
			adview1.destroy();
		}
	}
	
	@Override
	public void onPause() {
		super.onPause();
		if (adview1 != null) {
			adview1.pause();
		}
	}
	
	@Override
	public void onResume() {
		super.onResume();
		if (adview1 != null) {
			adview1.resume();
		}
	}
	public void _changeActivityFont(final String _fontname) {
		fontName = "fonts/".concat(_fontname.concat(".ttf"));
		overrideFonts(this,getWindow().getDecorView()); 
	} 
	private void overrideFonts(final android.content.Context context, final View v) {
		
		try {
			Typeface 
			typeace = Typeface.createFromAsset(getAssets(), fontName);;
			if ((v instanceof ViewGroup)) {
				ViewGroup vg = (ViewGroup) v;
				for (int i = 0;
				i < vg.getChildCount();
				i++) {
					View child = vg.getChildAt(i);
					overrideFonts(context, child);
				}
			} else {
				if ((v instanceof TextView)) {
					((TextView) v).setTypeface(typeace);
				} else {
					if ((v instanceof EditText )) {
						((EditText) v).setTypeface(typeace);
					} else {
						if ((v instanceof Button)) {
							((Button) v).setTypeface(typeace);
						}
					}
				}
			}
		}
		catch(Exception e)
		
		{
			SketchwareUtil.showMessage(getApplicationContext(), "Error Loading Font");
		};
	}
	
}