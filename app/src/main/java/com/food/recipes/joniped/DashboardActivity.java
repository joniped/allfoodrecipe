package com.food.recipes.joniped;

import android.animation.*;
import android.app.*;
import android.app.AlertDialog;
import android.content.*;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.*;
import android.graphics.*;
import android.graphics.Typeface;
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
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;
import com.google.android.material.appbar.AppBarLayout;
import java.io.*;
import java.text.*;
import java.util.*;
import java.util.regex.*;
import org.json.*;

public class DashboardActivity extends AppCompatActivity {
	
	private Toolbar _toolbar;
	private AppBarLayout _app_bar;
	private CoordinatorLayout _coordinator;
	private DrawerLayout _drawer;
	private String share = "";
	private String fontName = "";
	private String typeace = "";
	private String recipe = "";
	private String description = "";
	private String ingredient = "";
	private String instruction = "";
	
	private LinearLayout ln_1;
	private ScrollView vscr_1;
	private LinearLayout linearAdview;
	private ImageView imageview1;
	private TextView textview1;
	private ImageView im_2;
	private LinearLayout linear1;
	private LinearLayout local_dishes;
	private LinearLayout Nigerian_soup;
	private LinearLayout nin_q;
	private LinearLayout local_niaja_dish;
	private LinearLayout linear10;
	private LinearLayout naija_soup;
	private ImageView imageview2;
	private LinearLayout linear22;
	private TextView ld;
	private TextView textview3;
	private ImageView imageview3;
	private LinearLayout linear25;
	private TextView ns;
	private TextView textview9;
	private LinearLayout baking_recipe;
	private LinearLayout linear15;
	private LinearLayout juice_recipe;
	private ImageView imageview4;
	private LinearLayout linear30;
	private TextView pr;
	private TextView textview19;
	private ImageView imageview5;
	private LinearLayout linear31;
	private TextView jr;
	private TextView textview21;
	private LinearLayout cooking_tips;
	private LinearLayout linear16;
	private LinearLayout video_preparation;
	private ImageView imageview6;
	private LinearLayout linear28;
	private TextView fp;
	private TextView textview15;
	private ImageView imageview7;
	private LinearLayout linear33;
	private TextView textview24;
	private TextView textview25;
	private AdView adview1;
	private LinearLayout _drawer_background;
	private LinearLayout _drawer_linear1;
	private LinearLayout _drawer_home;
	private LinearLayout _drawer_video_tutorial;
	private LinearLayout _drawer_nigeria_local_dishes;
	private LinearLayout _drawer_nigeria_soup;
	private LinearLayout _drawer_baking_recipes;
	private LinearLayout _drawer_juice_recipe;
	private LinearLayout _drawer_cooking_preparation;
	private LinearLayout _drawer_customer_service;
	private LinearLayout _drawer_privacy_policy;
	private LinearLayout _drawer_rate_us_star;
	private LinearLayout _drawer_share_app;
	private LinearLayout _drawer_about_us;
	private LinearLayout _drawer_ln_5;
	private ImageView _drawer_im_5;
	private TextView _drawer_tv_6;
	private ImageView _drawer_imageview17;
	private TextView _drawer_textview16;
	private ImageView _drawer_im_4;
	private TextView _drawer_tv_4;
	private ImageView _drawer_imageview14;
	private TextView _drawer_textview13;
	private ImageView _drawer_imageview11;
	private TextView _drawer_textview10;
	private ImageView _drawer_im_1;
	private TextView _drawer_tv_1;
	private ImageView _drawer_im_2;
	private TextView _drawer_tv_2;
	private ImageView _drawer_im_3;
	private TextView _drawer_tv_3;
	private ImageView _drawer_imageview12;
	private TextView _drawer_textview11;
	private ImageView _drawer_imageview13;
	private TextView _drawer_textview12;
	private ImageView _drawer_imageview15;
	private TextView _drawer_textview14;
	private ImageView _drawer_imageview16;
	private TextView _drawer_textview15;
	private ImageView _drawer_imageview10;
	private TextView _drawer_textview9;
	private TextView _drawer_tv_5;
	
	private Intent intent = new Intent();
	private AlertDialog.Builder d;
	private AlertDialog.Builder exit;
	private Intent i2 = new Intent();
	private Intent i3 = new Intent();
	private Intent i4 = new Intent();
	private Intent i5 = new Intent();
	private Intent i6 = new Intent();
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.dashboard);
		initialize(_savedInstanceState);
		
		// It is causing a noticeable decrease in performance! We recommend you do this in the Application instead here if you know how.
		MobileAds.initialize(this);
		
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		_app_bar = findViewById(R.id._app_bar);
		_coordinator = findViewById(R.id._coordinator);
		_toolbar = findViewById(R.id._toolbar);
		setSupportActionBar(_toolbar);
		getSupportActionBar().setDisplayHomeAsUpEnabled(true);
		getSupportActionBar().setHomeButtonEnabled(true);
		_toolbar.setNavigationOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _v) {
				onBackPressed();
			}
		});
		_drawer = findViewById(R.id._drawer);
		ActionBarDrawerToggle _toggle = new ActionBarDrawerToggle(DashboardActivity.this, _drawer, _toolbar, R.string.app_name, R.string.app_name);
		_drawer.addDrawerListener(_toggle);
		_toggle.syncState();
		
		LinearLayout _nav_view = findViewById(R.id._nav_view);
		
		ln_1 = findViewById(R.id.ln_1);
		vscr_1 = findViewById(R.id.vscr_1);
		linearAdview = findViewById(R.id.linearAdview);
		imageview1 = findViewById(R.id.imageview1);
		textview1 = findViewById(R.id.textview1);
		im_2 = findViewById(R.id.im_2);
		linear1 = findViewById(R.id.linear1);
		local_dishes = findViewById(R.id.local_dishes);
		Nigerian_soup = findViewById(R.id.Nigerian_soup);
		nin_q = findViewById(R.id.nin_q);
		local_niaja_dish = findViewById(R.id.local_niaja_dish);
		linear10 = findViewById(R.id.linear10);
		naija_soup = findViewById(R.id.naija_soup);
		imageview2 = findViewById(R.id.imageview2);
		linear22 = findViewById(R.id.linear22);
		ld = findViewById(R.id.ld);
		textview3 = findViewById(R.id.textview3);
		imageview3 = findViewById(R.id.imageview3);
		linear25 = findViewById(R.id.linear25);
		ns = findViewById(R.id.ns);
		textview9 = findViewById(R.id.textview9);
		baking_recipe = findViewById(R.id.baking_recipe);
		linear15 = findViewById(R.id.linear15);
		juice_recipe = findViewById(R.id.juice_recipe);
		imageview4 = findViewById(R.id.imageview4);
		linear30 = findViewById(R.id.linear30);
		pr = findViewById(R.id.pr);
		textview19 = findViewById(R.id.textview19);
		imageview5 = findViewById(R.id.imageview5);
		linear31 = findViewById(R.id.linear31);
		jr = findViewById(R.id.jr);
		textview21 = findViewById(R.id.textview21);
		cooking_tips = findViewById(R.id.cooking_tips);
		linear16 = findViewById(R.id.linear16);
		video_preparation = findViewById(R.id.video_preparation);
		imageview6 = findViewById(R.id.imageview6);
		linear28 = findViewById(R.id.linear28);
		fp = findViewById(R.id.fp);
		textview15 = findViewById(R.id.textview15);
		imageview7 = findViewById(R.id.imageview7);
		linear33 = findViewById(R.id.linear33);
		textview24 = findViewById(R.id.textview24);
		textview25 = findViewById(R.id.textview25);
		adview1 = findViewById(R.id.adview1);
		_drawer_background = _nav_view.findViewById(R.id.background);
		_drawer_linear1 = _nav_view.findViewById(R.id.linear1);
		_drawer_home = _nav_view.findViewById(R.id.home);
		_drawer_video_tutorial = _nav_view.findViewById(R.id.video_tutorial);
		_drawer_nigeria_local_dishes = _nav_view.findViewById(R.id.nigeria_local_dishes);
		_drawer_nigeria_soup = _nav_view.findViewById(R.id.nigeria_soup);
		_drawer_baking_recipes = _nav_view.findViewById(R.id.baking_recipes);
		_drawer_juice_recipe = _nav_view.findViewById(R.id.juice_recipe);
		_drawer_cooking_preparation = _nav_view.findViewById(R.id.cooking_preparation);
		_drawer_customer_service = _nav_view.findViewById(R.id.customer_service);
		_drawer_privacy_policy = _nav_view.findViewById(R.id.privacy_policy);
		_drawer_rate_us_star = _nav_view.findViewById(R.id.rate_us_star);
		_drawer_share_app = _nav_view.findViewById(R.id.share_app);
		_drawer_about_us = _nav_view.findViewById(R.id.about_us);
		_drawer_ln_5 = _nav_view.findViewById(R.id.ln_5);
		_drawer_im_5 = _nav_view.findViewById(R.id.im_5);
		_drawer_tv_6 = _nav_view.findViewById(R.id.tv_6);
		_drawer_imageview17 = _nav_view.findViewById(R.id.imageview17);
		_drawer_textview16 = _nav_view.findViewById(R.id.textview16);
		_drawer_im_4 = _nav_view.findViewById(R.id.im_4);
		_drawer_tv_4 = _nav_view.findViewById(R.id.tv_4);
		_drawer_imageview14 = _nav_view.findViewById(R.id.imageview14);
		_drawer_textview13 = _nav_view.findViewById(R.id.textview13);
		_drawer_imageview11 = _nav_view.findViewById(R.id.imageview11);
		_drawer_textview10 = _nav_view.findViewById(R.id.textview10);
		_drawer_im_1 = _nav_view.findViewById(R.id.im_1);
		_drawer_tv_1 = _nav_view.findViewById(R.id.tv_1);
		_drawer_im_2 = _nav_view.findViewById(R.id.im_2);
		_drawer_tv_2 = _nav_view.findViewById(R.id.tv_2);
		_drawer_im_3 = _nav_view.findViewById(R.id.im_3);
		_drawer_tv_3 = _nav_view.findViewById(R.id.tv_3);
		_drawer_imageview12 = _nav_view.findViewById(R.id.imageview12);
		_drawer_textview11 = _nav_view.findViewById(R.id.textview11);
		_drawer_imageview13 = _nav_view.findViewById(R.id.imageview13);
		_drawer_textview12 = _nav_view.findViewById(R.id.textview12);
		_drawer_imageview15 = _nav_view.findViewById(R.id.imageview15);
		_drawer_textview14 = _nav_view.findViewById(R.id.textview14);
		_drawer_imageview16 = _nav_view.findViewById(R.id.imageview16);
		_drawer_textview15 = _nav_view.findViewById(R.id.textview15);
		_drawer_imageview10 = _nav_view.findViewById(R.id.imageview10);
		_drawer_textview9 = _nav_view.findViewById(R.id.textview9);
		_drawer_tv_5 = _nav_view.findViewById(R.id.tv_5);
		d = new AlertDialog.Builder(this);
		exit = new AlertDialog.Builder(this);
		
		imageview1.setOnClickListener(_v -> _drawer.openDrawer(GravityCompat.START));
		
		imageview2.setOnClickListener(_v -> {
			intent.setClass(getApplicationContext(), NigeiraLocalDishesActivity.class);
			startActivity(intent);
		});
		
		imageview3.setOnClickListener(_v -> {
			intent.setClass(getApplicationContext(), NigerianSoupActivity.class);
			startActivity(intent);
		});
		
		imageview4.setOnClickListener(_v -> {
			intent.setClass(getApplicationContext(), BakingRecipeActivity.class);
			startActivity(intent);
		});
		
		imageview5.setOnClickListener(_v -> {
			intent.setClass(getApplicationContext(), JuiceRecipeActivity.class);
			startActivity(intent);
		});
		
		imageview6.setOnClickListener(_v -> {
			intent.setClass(getApplicationContext(), CookingPreparationActivity.class);
			startActivity(intent);
		});
		
		imageview7.setOnClickListener(_v -> {
			intent.setClass(getApplicationContext(), VideoTutorialActivity.class);
			startActivity(intent);
		});
		
		_drawer_home.setOnClickListener(_v -> _drawer.closeDrawer(GravityCompat.START));
		
		_drawer_nigeria_local_dishes.setOnClickListener(_v -> {
			i5.setClass(getApplicationContext(), NigeiraLocalDishesActivity.class);
			startActivity(i5);
		});
		
		_drawer_nigeria_soup.setOnClickListener(_v -> {
			i4.setClass(getApplicationContext(), NigerianSoupActivity.class);
			startActivity(i4);
		});
		
		_drawer_baking_recipes.setOnClickListener(_v -> {
			i3.setClass(getApplicationContext(), BakingRecipeActivity.class);
			startActivity(i3);
		});
		
		_drawer_juice_recipe.setOnClickListener(_v -> {
			i2.setClass(getApplicationContext(), JuiceRecipeActivity.class);
			startActivity(i2);
		});
		
		_drawer_cooking_preparation.setOnClickListener(_v -> {
			intent.setClass(getApplicationContext(), CookingPreparationActivity.class);
			startActivity(intent);
		});
		
		_drawer_customer_service.setOnClickListener(_v -> {
			d.setTitle("Customer Support");
			d.setMessage("If You Have Any Issue Regarding The App Message Our Support");
			d.setPositiveButton("Contact Us", new DialogInterface.OnClickListener() {
				@Override
				public void onClick(DialogInterface _dialog, int _which) {
					intent.setAction(Intent.ACTION_VIEW);
					intent.setData(Uri.parse("mailto:".concat("ucheemmanuel27@gmail.com")));
					startActivity(intent);
				}
			});
			d.setNegativeButton("Close", new DialogInterface.OnClickListener() {
				@Override
				public void onClick(DialogInterface _dialog, int _which) {
					
				}
			});
			d.create().show();
		});
		
		_drawer_privacy_policy.setOnClickListener(_v -> {
			d.setTitle("Privacy Policy");
			d.setMessage("Soon");
			d.setPositiveButton("Close", new DialogInterface.OnClickListener() {
				@Override
				public void onClick(DialogInterface _dialog, int _which) {
					
				}
			});
			d.create().show();
		});
		
		_drawer_rate_us_star.setOnClickListener(_v -> {
			intent.setAction(Intent.ACTION_VIEW);
			intent.setData(Uri.parse("https://play.google.com/store/apps/details?id=com.KillerBeanStudios.KillerBeanUnleashed"));
			startActivity(intent);
		});
		
		_drawer_share_app.setOnClickListener(_v -> {
			share = "All Food Recipes App";
			Intent i = new Intent(android.content.Intent.ACTION_SEND);i.setType("text/plain"); i.putExtra(android.content.Intent.EXTRA_TEXT, share); startActivity(Intent.createChooser(i,"Share using"));
		});
		
		_drawer_about_us.setOnClickListener(_v -> {
			intent.setClass(getApplicationContext(), AboutUsActivity.class);
			startActivity(intent);
		});
	}
	
	private void initializeLogic() {
		getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
		getWindow().setStatusBarColor(0xFFFFFFFF);
		setTitle("All Nigerian Food Recipe");
		getSupportActionBar().hide();
		final LinearLayout _nav_view = (LinearLayout) findViewById(R.id._nav_view); _nav_view.setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(Color.TRANSPARENT));
		vscr_1.setVerticalScrollBarEnabled(false);
		_changeActivityFont("quicksandbold");
		{
			AdRequest adRequest = new AdRequest.Builder().build();
			adview1.loadAd(adRequest);
		}
		ld.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/quicksandbold.ttf"), 1);
		ns.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/quicksandbold.ttf"), 1);
		pr.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/quicksandbold.ttf"), 1);
		jr.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/quicksandbold.ttf"), 1);
		fp.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/quicksandbold.ttf"), 1);
		textview24.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/quicksandbold.ttf"), 1);
		local_niaja_dish.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)5, 0xFFFFFFFF));
		naija_soup.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)5, 0xFFFFFFFF));
		baking_recipe.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)5, 0xFFFFFFFF));
		juice_recipe.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)5, 0xFFFFFFFF));
		cooking_tips.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)5, 0xFFFFFFFF));
		video_preparation.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)5, 0xFFFFFFFF));
	}
	
	@Override
	public void onBackPressed() {
		exit.setTitle("Exit App");
		exit.setIcon(R.drawable.cloud_41);
		exit.setMessage("Are You Sure You Want To Exit App");
		exit.setPositiveButton("Exit", new DialogInterface.OnClickListener() {
			@Override
			public void onClick(DialogInterface _dialog, int _which) {
				finishAffinity();
			}
		});
		exit.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
			@Override
			public void onClick(DialogInterface _dialog, int _which) {
				
			}
		});
		exit.setNeutralButton("Rate Us", new DialogInterface.OnClickListener() {
			@Override
			public void onClick(DialogInterface _dialog, int _which) {
				intent.setAction(Intent.ACTION_VIEW);
				intent.setData(Uri.parse("https://play.google.com/store/apps/details?id=com.KillerBeanStudios.KillerBeanUnleashed"));
				startActivity(intent);
			}
		});
		exit.create().show();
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