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

public class VideoTutorialActivity extends AppCompatActivity {
	
	private String fontName = "";
	private String typeace = "";
	
	private LinearLayout linear1;
	private ScrollView vscroll1;
	private AdView adview1;
	private LinearLayout ln_1;
	private ImageView imageview1;
	private TextView textview1;
	private LinearLayout linear227;
	private LinearLayout linear228;
	private LinearLayout bitterleaf;
	private LinearLayout linear230;
	private LinearLayout BangaSoup;
	private ImageView imageview4;
	private LinearLayout bitter_leaf;
	private TextView textview4;
	private ImageView imageview5;
	private LinearLayout banga_soup;
	private TextView textview5;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.video_tutorial);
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
		linear227 = findViewById(R.id.linear227);
		linear228 = findViewById(R.id.linear228);
		bitterleaf = findViewById(R.id.bitterleaf);
		linear230 = findViewById(R.id.linear230);
		BangaSoup = findViewById(R.id.BangaSoup);
		imageview4 = findViewById(R.id.imageview4);
		bitter_leaf = findViewById(R.id.bitter_leaf);
		textview4 = findViewById(R.id.textview4);
		imageview5 = findViewById(R.id.imageview5);
		banga_soup = findViewById(R.id.banga_soup);
		textview5 = findViewById(R.id.textview5);
	}
	
	private void initializeLogic() {
		_changeActivityFont("quicksandbold");
		_app_ui();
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
	
	
	public void _app_ui() {
		bitter_leaf.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)7, 0xFF000000));
		bitterleaf.setElevation((float)10);
		banga_soup.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)7, 0xFF000000));
		BangaSoup.setElevation((float)10);
	}
	
}