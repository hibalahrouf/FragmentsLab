package com.example.fragmentslab;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class FirstFragment extends Fragment {

    private TextView messageText;
    private Button actionBtn;

    public FirstFragment() {
        // This constructor passes the layout ID to the base Fragment class
        // so you don't need to override onCreateView.
        super(R.layout.fragment_first);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Bind the views using the 'view' object passed into this method
        messageText = view.findViewById(R.id.txtMessage);
        actionBtn = view.findViewById(R.id.btnAction);

        actionBtn.setOnClickListener(v ->
                messageText.setText("Salut depuis le Fragment 1 👋")
        );
    }
}