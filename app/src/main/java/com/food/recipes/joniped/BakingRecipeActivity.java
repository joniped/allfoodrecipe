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

public class BakingRecipeActivity extends AppCompatActivity {
	
	private String fontName = "";
	private String typeace = "";
	
	private LinearLayout linear1;
	private ScrollView vscroll2;
	private AdView adview1;
	private LinearLayout ln_1;
	private ImageView imageview1;
	private TextView textview1;
	private LinearLayout linear3;
	private LinearLayout local_dishes;
	private LinearLayout linear26;
	private LinearLayout linear32;
	private LinearLayout linear44;
	private LinearLayout linear38;
	private LinearLayout linear50;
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
	private LinearLayout linear45;
	private LinearLayout linear46;
	private LinearLayout linear47;
	private ImageView imageview10;
	private LinearLayout linear48;
	private TextView textview8;
	private ImageView imageview11;
	private LinearLayout linear49;
	private TextView textview9;
	private LinearLayout linear39;
	private LinearLayout linear40;
	private LinearLayout linear41;
	private ImageView imageview8;
	private LinearLayout linear42;
	private TextView textview6;
	private ImageView imageview9;
	private LinearLayout linear43;
	private TextView textview7;
	private LinearLayout linear51;
	private LinearLayout linear52;
	private LinearLayout linear53;
	private ImageView imageview12;
	private LinearLayout linear54;
	private TextView textview10;
	private ImageView imageview13;
	private LinearLayout linear55;
	private TextView textview11;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.baking_recipe);
		initialize(_savedInstanceState);
		
		// It is causing a noticeable decrease in performance! We recommend you do this in the Application instead here if you know how.
		MobileAds.initialize(this);
		
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear1 = findViewById(R.id.linear1);
		vscroll2 = findViewById(R.id.vscroll2);
		adview1 = findViewById(R.id.adview1);
		ln_1 = findViewById(R.id.ln_1);
		imageview1 = findViewById(R.id.imageview1);
		textview1 = findViewById(R.id.textview1);
		linear3 = findViewById(R.id.linear3);
		local_dishes = findViewById(R.id.local_dishes);
		linear26 = findViewById(R.id.linear26);
		linear32 = findViewById(R.id.linear32);
		linear44 = findViewById(R.id.linear44);
		linear38 = findViewById(R.id.linear38);
		linear50 = findViewById(R.id.linear50);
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
		linear45 = findViewById(R.id.linear45);
		linear46 = findViewById(R.id.linear46);
		linear47 = findViewById(R.id.linear47);
		imageview10 = findViewById(R.id.imageview10);
		linear48 = findViewById(R.id.linear48);
		textview8 = findViewById(R.id.textview8);
		imageview11 = findViewById(R.id.imageview11);
		linear49 = findViewById(R.id.linear49);
		textview9 = findViewById(R.id.textview9);
		linear39 = findViewById(R.id.linear39);
		linear40 = findViewById(R.id.linear40);
		linear41 = findViewById(R.id.linear41);
		imageview8 = findViewById(R.id.imageview8);
		linear42 = findViewById(R.id.linear42);
		textview6 = findViewById(R.id.textview6);
		imageview9 = findViewById(R.id.imageview9);
		linear43 = findViewById(R.id.linear43);
		textview7 = findViewById(R.id.textview7);
		linear51 = findViewById(R.id.linear51);
		linear52 = findViewById(R.id.linear52);
		linear53 = findViewById(R.id.linear53);
		imageview12 = findViewById(R.id.imageview12);
		linear54 = findViewById(R.id.linear54);
		textview10 = findViewById(R.id.textview10);
		imageview13 = findViewById(R.id.imageview13);
		linear55 = findViewById(R.id.linear55);
		textview11 = findViewById(R.id.textview11);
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