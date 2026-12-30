package com.food.recipes.joniped;

import android.animation.*;
import android.app.*;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.*;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.media.*;
import android.net.*;
import android.net.Uri;
import android.os.*;
import android.text.*;
import android.text.style.*;
import android.util.*;
import android.view.*;
import android.view.View;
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
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import java.io.*;
import java.text.*;
import java.util.*;
import java.util.Timer;
import java.util.TimerTask;
import java.util.regex.*;
import org.json.*;

public class ViewRecipeActivity extends AppCompatActivity {
	
	private Timer _timer = new Timer();
	private String _ad_unit_id;
	
	private String fontName = "";
	private String typeace = "";
	
	private ScrollView vscr_1;
	private LinearLayout ln_15;
	private LinearLayout ln_3;
	private LinearLayout ln_4;
	private LinearLayout ln_13;
	private LinearLayout des;
	private LinearLayout ingre;
	private LinearLayout instru;
	private LinearLayout ln_6;
	private LinearLayout ln_7;
	private ImageView receive_image;
	private ImageView imageview1;
	private TextView textview1;
	private ImageView im_1;
	private TextView tv_1;
	private TextView Description;
	private TextView receive_description;
	private LinearLayout ingredient;
	private TextView receive_ingredient;
	private TextView Ingredients;
	private LinearLayout instruction;
	private TextView receive_instruction;
	private TextView Instructions;
	private AdView adview1;
	
	private Intent intent = new Intent();
	private TimerTask timer;
	private SharedPreferences sp;
	private ProgressDialog prog;
	private RequestNetwork request;
	private RequestNetwork.RequestListener _request_request_listener;
	private InterstitialAd interstitial;
	private InterstitialAdLoadCallback _interstitial_interstitial_ad_load_callback;
	private FullScreenContentCallback _interstitial_full_screen_content_callback;
	private AlertDialog.Builder d;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.view_recipe);
		initialize(_savedInstanceState);
		
		// It is causing a noticeable decrease in performance! We recommend you do this in the Application instead here if you know how.
		MobileAds.initialize(this);
		_ad_unit_id = "ca-app-pub-3940256099942544/1033173712";
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		vscr_1 = findViewById(R.id.vscr_1);
		ln_15 = findViewById(R.id.ln_15);
		ln_3 = findViewById(R.id.ln_3);
		ln_4 = findViewById(R.id.ln_4);
		ln_13 = findViewById(R.id.ln_13);
		des = findViewById(R.id.des);
		ingre = findViewById(R.id.ingre);
		instru = findViewById(R.id.instru);
		ln_6 = findViewById(R.id.ln_6);
		ln_7 = findViewById(R.id.ln_7);
		receive_image = findViewById(R.id.receive_image);
		imageview1 = findViewById(R.id.imageview1);
		textview1 = findViewById(R.id.textview1);
		im_1 = findViewById(R.id.im_1);
		tv_1 = findViewById(R.id.tv_1);
		Description = findViewById(R.id.Description);
		receive_description = findViewById(R.id.receive_description);
		ingredient = findViewById(R.id.ingredient);
		receive_ingredient = findViewById(R.id.receive_ingredient);
		Ingredients = findViewById(R.id.Ingredients);
		instruction = findViewById(R.id.instruction);
		receive_instruction = findViewById(R.id.receive_instruction);
		Instructions = findViewById(R.id.Instructions);
		adview1 = findViewById(R.id.adview1);
		sp = getSharedPreferences("sp", Activity.MODE_PRIVATE);
		request = new RequestNetwork(this);
		d = new AlertDialog.Builder(this);
		
		imageview1.setOnClickListener(_v -> {
			intent.setClass(getApplicationContext(), DashboardActivity.class);
			startActivity(intent);
		});
		
		_request_request_listener = new RequestNetwork.RequestListener() {
			@Override
			public void onResponse(String _param1, String _param2, HashMap<String, Object> _param3) {
				final String _tag = _param1;
				final String _response = _param2;
				final HashMap<String, Object> _responseHeaders = _param3;
				
			}
			
			@Override
			public void onErrorResponse(String _param1, String _param2) {
				final String _tag = _param1;
				final String _message = _param2;
				
			}
		};
		
		_interstitial_interstitial_ad_load_callback = new InterstitialAdLoadCallback() {
			@Override
			public void onAdLoaded(InterstitialAd _param1) {
				
			}
			
			@Override
			public void onAdFailedToLoad(LoadAdError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		
		_interstitial_full_screen_content_callback = new FullScreenContentCallback() {
			@Override
			public void onAdDismissedFullScreenContent() {
				
			}
			
			@Override
			public void onAdFailedToShowFullScreenContent(AdError _adError) {
				final int _errorCode = _adError.getCode();
				final String _errorMessage = _adError.getMessage();
				
			}
			
			@Override
			public void onAdShowedFullScreenContent() {
				
			}
		};
	}
	
	private void initializeLogic() {
		tv_1.setText(getIntent().getStringExtra("a"));
		receive_description.setText(getIntent().getStringExtra("b"));
		receive_ingredient.setText(getIntent().getStringExtra("c"));
		receive_instruction.setText(getIntent().getStringExtra("d"));
		_changeActivityFont("quicksandbold");
		ingredient.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, Color.TRANSPARENT, 0xFFE9AB17));
		instruction.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, Color.TRANSPARENT, 0xFFFF0000));
		ln_13.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, Color.TRANSPARENT, 0xFF191919));
		{
			AdRequest adRequest = new AdRequest.Builder().build();
			adview1.loadAd(adRequest);
		}
		ingre.setElevation((float)5);
		des.setElevation((float)5);
		instru.setElevation((float)5);
	}
	
	@Override
	public void onBackPressed() {
		finish();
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