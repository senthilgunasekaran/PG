package com.pgmanager.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

/** First screen: asks for the PG Manager website address. Also opened from "App settings". */
public class SetupActivity extends Activity {

    private EditText urlField;
    private TextView errorText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_setup);
        urlField = findViewById(R.id.url);
        errorText = findViewById(R.id.error);
        Button open = findViewById(R.id.open);

        String current = Prefs.getUrl(this);
        if (!current.isEmpty()) urlField.setText(current);

        open.setOnClickListener(v -> save());
        urlField.setOnEditorActionListener((TextView v, int actionId, KeyEvent e) -> {
            if (actionId == EditorInfo.IME_ACTION_GO) { save(); return true; }
            return false;
        });
    }

    private void save() {
        String url = Prefs.normalize(urlField.getText().toString());
        if (!Prefs.isValid(url)) {
            showError(getString(R.string.error_empty));
            return;
        }
        if (Prefs.isLocalhost(url)) {
            showError(getString(R.string.error_localhost));
            return;
        }
        Prefs.setUrl(this, url);
        Intent i = new Intent(this, MainActivity.class);
        i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(i);
        finish();
    }

    private void showError(String msg) {
        errorText.setText(msg);
        errorText.setVisibility(View.VISIBLE);
    }
}
