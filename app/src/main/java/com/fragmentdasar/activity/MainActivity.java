package com.fragmentdasar.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.fragmentdasar.R;
import com.fragmentdasar.fragment.AboutFragment;
import com.fragmentdasar.fragment.HelpFragment;
import com.fragmentdasar.fragment.HomeFragment;

public class MainActivity extends FragmentActivity implements View.OnClickListener {

    Button btn_about;
    Button btn_exit;
    Button btn_help;
    Button btn_home;

    AboutFragment fragmentAbout;
    HelpFragment fragmentHelp;
    HomeFragment fragmentHome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btn_about = findViewById(R.id.btn_about);
        btn_exit = findViewById(R.id.btn_exit);
        btn_help = findViewById(R.id.btn_help);
        btn_home = findViewById(R.id.btn_home);

        btn_about.setOnClickListener(this);
        btn_exit.setOnClickListener(this);
        btn_help.setOnClickListener(this);
        btn_home.setOnClickListener(this);
        };

    void menuHome() {
        fragmentHome = new HomeFragment();
        FragmentTransaction ft = getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.container, fragmentHome);
        ft.commit();
    }
    void menuHelp() {
        fragmentHelp = new HelpFragment();
        FragmentTransaction ft = getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.container, fragmentHelp);
        ft.commit();
    }
    void menuAbout() {
        fragmentAbout = new AboutFragment();
        FragmentTransaction ft = getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.container, fragmentAbout);
        ft.commit();
    }
    void menuExit(){
        finish();
    }

    @Override
    public void onClick(View v) {
        if (v == btn_home){
            menuHome();
        }
        if (v == btn_help){
            menuHelp();
        }
        if (v == btn_about){
            menuAbout();
        }
        if (v == btn_exit){
            menuExit();
        }
    }
}
