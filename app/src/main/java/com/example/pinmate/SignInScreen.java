package com.example.pinmate;

import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.widget.CompoundButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;

import com.example.pinmate.databinding.ActivitySignInScreenBinding;
import com.google.android.material.snackbar.Snackbar;

public class SignInScreen extends AppCompatActivity {

    private ActivitySignInScreenBinding binding;
    private SharedPreferences prefs;

    private static final String PREFS_NAME = "login_prefs";
    private static final String KEY_USERNAME = "username";
    private static final String KEY_PASSWORD = "password";
    private static final String KEY_REMEMBER = "remember_me";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        binding = ActivitySignInScreenBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        if (prefs.getBoolean(KEY_REMEMBER, false)) {
            binding.etSignInUsername.setText(prefs.getString(KEY_USERNAME, ""));
            binding.etSignInPassword.setText(prefs.getString(KEY_PASSWORD, ""));
            binding.cbRememberMe.setChecked(true);
        }

        if (getIntent() != null) {
            String savedUsername = getIntent().getStringExtra("username");
            String savedPassword = getIntent().getStringExtra("password");
            if (savedUsername != null) {
                binding.etSignInUsername.setText(savedUsername);
            }
            if (savedPassword != null) {
                binding.etSignInPassword.setText(savedPassword);
            }
        }

        binding.cbRememberMe.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    showCustomSnackbar("Your username and password will be saved", Color.parseColor("#FF5C60"));
                } else {
                    SharedPreferences.Editor editor = prefs.edit();
                    editor.remove(KEY_USERNAME);
                    editor.remove(KEY_PASSWORD);
                    editor.putBoolean(KEY_REMEMBER, false);
                    editor.apply();
                    showCustomSnackbar("Your username and password have been deleted", Color.parseColor("#FF5C60"));
                }
            }
        });

        binding.tvSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SignInScreen.this, SignUpScreen.class);
                startActivity(intent);
                finish();
            }
        });

        binding.btnSignIn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = binding.etSignInUsername.getText().toString().trim();
                String password = binding.etSignInPassword.getText().toString().trim();

                if (username.isEmpty()) {
                    binding.etSignInUsername.setError("Fill username");
                    binding.etSignInUsername.requestFocus();
                    return;
                }
                if (password.isEmpty()) {
                    binding.etSignInPassword.setError("Fill password");
                    binding.etSignInPassword.requestFocus();
                    return;
                }

                SharedPreferences.Editor editor = prefs.edit();
                if (binding.cbRememberMe.isChecked()) {
                    editor.putString(KEY_USERNAME, username);
                    editor.putString(KEY_PASSWORD, password);
                    editor.putBoolean(KEY_REMEMBER, true);
                    editor.apply();
                }


                Intent intent = new Intent(SignInScreen.this, MainActivity.class);
                intent.putExtra("username", username);
                startActivity(intent);
                finish();
            }
        });
    }

    private void showCustomSnackbar(String message, int textColor) {
        Snackbar snackbar = Snackbar.make(binding.getRoot(), message, Snackbar.LENGTH_SHORT);
        View snackbarView = snackbar.getView();

        snackbarView.setBackground(ContextCompat.getDrawable(this, R.drawable.bg_snackbar_white));
        snackbarView.setBackgroundTintList(ColorStateList.valueOf(Color.WHITE));

        float elevationPx = TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP,
                8f,
                getResources().getDisplayMetrics()
        );
        ViewCompat.setElevation(snackbarView, elevationPx);

        snackbar.setTextColor(textColor);

        snackbar.show();
    }


}