package com.food.recipes.joniped;

import android.animation.*;
import android.app.*;
import android.content.*;
import android.content.Intent;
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
import android.view.View.*;
import android.view.animation.*;
import android.webkit.*;
import android.widget.*;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.ads.MobileAds;
import java.io.*;
import java.text.*;
import java.util.*;
import java.util.Timer;
import java.util.TimerTask;
import java.util.regex.*;
import org.json.*;

public class MainActivity extends AppCompatActivity {
	
	private Timer _timer = new Timer();
	
	private String fontName = "";
	private String typeace = "";
	
	private LinearLayout ln_1;
	private LinearLayout ln_2;
	private ImageView im_1;
	private ProgressBar pbar_1;
	private TextView tv_1;
	
	private Intent intent = new Intent();
	private TimerTask timer;
	private RequestNetwork request;
	private RequestNetwork.RequestListener _request_request_listener;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.main);
		initialize(_savedInstanceState);
		
		// It is causing a noticeable decrease in performance! We recommend you do this in the Application instead here if you know how.
		MobileAds.initialize(this);
		
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		ln_1 = findViewById(R.id.ln_1);
		ln_2 = findViewById(R.id.ln_2);
		im_1 = findViewById(R.id.im_1);
		pbar_1 = findViewById(R.id.pbar_1);
		tv_1 = findViewById(R.id.tv_1);
		request = new RequestNetwork(this);
		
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
	}
	
	private void initializeLogic() {
		getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
		getWindow().setStatusBarColor(0xFFFFFFFF);
		_changeActivityFont("quicksandbold");
		if (SketchwareUtil.isConnected(getApplicationContext())) {
			timer = new TimerTask() {
				@Override
				public void run() {
					runOnUiThread(() -> {
						intent.setClass(getApplicationContext(), DashboardActivity.class);
						startActivity(intent);
						finish();
					});
				}
			};
			_timer.schedule(timer, 5000);
		} else {
			timer = new TimerTask() {
				@Override
				public void run() {
					runOnUiThread(() -> {
						intent.setClass(getApplicationContext(), NetActivity.class);
						startActivity(intent);
						finish();
					});
				}
			};
			_timer.schedule(timer, 500);
		}
	}
	
	@Override
	public void onResume() {
		super.onResume();
		request.startRequestNetwork(RequestNetworkController.GET, "https://www.dashboard.applovin.com", "A", _request_request_listener);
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
