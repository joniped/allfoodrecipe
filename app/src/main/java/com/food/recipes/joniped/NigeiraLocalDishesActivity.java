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

public class NigeiraLocalDishesActivity extends AppCompatActivity {
	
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
	private LinearLayout linear111;
	private LinearLayout linear123;
	private LinearLayout linear117;
	private LinearLayout linear129;
	private LinearLayout linear141;
	private LinearLayout local_niaja_dish;
	private LinearLayout linear10;
	private LinearLayout naija_soup;
	private ImageView imageview2;
	private LinearLayout linear22;
	private TextView ld;
	private ImageView imageview3;
	private LinearLayout linear25;
	private TextView ns;
	private LinearLayout linear112;
	private LinearLayout linear113;
	private LinearLayout linear114;
	private ImageView imageview32;
	private LinearLayout linear115;
	private TextView textview30;
	private ImageView imageview33;
	private LinearLayout linear116;
	private TextView textview31;
	private LinearLayout linear124;
	private LinearLayout linear125;
	private LinearLayout linear126;
	private ImageView imageview36;
	private LinearLayout linear127;
	private TextView textview34;
	private ImageView imageview37;
	private LinearLayout linear128;
	private TextView textview35;
	private LinearLayout linear118;
	private LinearLayout linear119;
	private LinearLayout linear120;
	private ImageView imageview34;
	private LinearLayout linear121;
	private TextView textview32;
	private ImageView imageview35;
	private LinearLayout linear122;
	private TextView textview33;
	private LinearLayout linear130;
	private LinearLayout linear131;
	private LinearLayout linear132;
	private ImageView imageview38;
	private LinearLayout linear133;
	private TextView textview36;
	private ImageView imageview39;
	private LinearLayout linear134;
	private TextView textview37;
	private LinearLayout linear142;
	private LinearLayout linear143;
	private LinearLayout linear144;
	private ImageView imageview42;
	private LinearLayout linear145;
	private TextView textview40;
	private ImageView imageview43;
	private LinearLayout linear146;
	private TextView textview41;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.nigeira_local_dishes);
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
		linear111 = findViewById(R.id.linear111);
		linear123 = findViewById(R.id.linear123);
		linear117 = findViewById(R.id.linear117);
		linear129 = findViewById(R.id.linear129);
		linear141 = findViewById(R.id.linear141);
		local_niaja_dish = findViewById(R.id.local_niaja_dish);
		linear10 = findViewById(R.id.linear10);
		naija_soup = findViewById(R.id.naija_soup);
		imageview2 = findViewById(R.id.imageview2);
		linear22 = findViewById(R.id.linear22);
		ld = findViewById(R.id.ld);
		imageview3 = findViewById(R.id.imageview3);
		linear25 = findViewById(R.id.linear25);
		ns = findViewById(R.id.ns);
		linear112 = findViewById(R.id.linear112);
		linear113 = findViewById(R.id.linear113);
		linear114 = findViewById(R.id.linear114);
		imageview32 = findViewById(R.id.imageview32);
		linear115 = findViewById(R.id.linear115);
		textview30 = findViewById(R.id.textview30);
		imageview33 = findViewById(R.id.imageview33);
		linear116 = findViewById(R.id.linear116);
		textview31 = findViewById(R.id.textview31);
		linear124 = findViewById(R.id.linear124);
		linear125 = findViewById(R.id.linear125);
		linear126 = findViewById(R.id.linear126);
		imageview36 = findViewById(R.id.imageview36);
		linear127 = findViewById(R.id.linear127);
		textview34 = findViewById(R.id.textview34);
		imageview37 = findViewById(R.id.imageview37);
		linear128 = findViewById(R.id.linear128);
		textview35 = findViewById(R.id.textview35);
		linear118 = findViewById(R.id.linear118);
		linear119 = findViewById(R.id.linear119);
		linear120 = findViewById(R.id.linear120);
		imageview34 = findViewById(R.id.imageview34);
		linear121 = findViewById(R.id.linear121);
		textview32 = findViewById(R.id.textview32);
		imageview35 = findViewById(R.id.imageview35);
		linear122 = findViewById(R.id.linear122);
		textview33 = findViewById(R.id.textview33);
		linear130 = findViewById(R.id.linear130);
		linear131 = findViewById(R.id.linear131);
		linear132 = findViewById(R.id.linear132);
		imageview38 = findViewById(R.id.imageview38);
		linear133 = findViewById(R.id.linear133);
		textview36 = findViewById(R.id.textview36);
		imageview39 = findViewById(R.id.imageview39);
		linear134 = findViewById(R.id.linear134);
		textview37 = findViewById(R.id.textview37);
		linear142 = findViewById(R.id.linear142);
		linear143 = findViewById(R.id.linear143);
		linear144 = findViewById(R.id.linear144);
		imageview42 = findViewById(R.id.imageview42);
		linear145 = findViewById(R.id.linear145);
		textview40 = findViewById(R.id.textview40);
		imageview43 = findViewById(R.id.imageview43);
		linear146 = findViewById(R.id.linear146);
		textview41 = findViewById(R.id.textview41);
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
	
	
	public void _RoundAndBorder(final View _view, final String _color1, final double _border, final String _color2, final double _round) {
		android.graphics.drawable.GradientDrawable gd = new android.graphics.drawable.GradientDrawable();
		gd.setColor(Color.parseColor(_color1));
		gd.setCornerRadius((int) _round);
		gd.setStroke((int) _border, Color.parseColor(_color2));
		_view.setBackground(gd);
	}
	
}