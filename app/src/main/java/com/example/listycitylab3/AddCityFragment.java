package com.example.listycitylab3;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

public class AddCityFragment extends DialogFragment {

    interface AddCityDialogListener {
        void addCity(City city);
        void refreshCities();
    }

    private static final String ARG_CITY = "city";
    private City editingCity = null;

    public static AddCityFragment newInstance(City city) {
        AddCityFragment fragment = new AddCityFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_CITY, city);
        fragment.setArguments(args);
        return fragment;
    }

    private AddCityDialogListener listener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof AddCityDialogListener) {
            listener = (AddCityDialogListener) context;
        } else {
            throw new RuntimeException(context + " must implement AddCityDialogListener");
        }
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        View view = LayoutInflater.from(getContext())
                .inflate(R.layout.fragment_add_city, null);

        EditText editCityName = view.findViewById(R.id.edit_text_city_text);
        EditText editProvinceName = view.findViewById(R.id.edit_text_province_text);

        // Check if we are editing an existing city
        Bundle args = getArguments();
        if (args != null) {
            editingCity = (City) args.getSerializable(ARG_CITY);
        }

        // If editing, pre-fill the fields
        if (editingCity != null) {
            editCityName.setText(editingCity.getName());
            editProvinceName.setText(editingCity.getProvince());
        }

        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());

        String title = (editingCity == null) ? "Add a city" : "Edit a city";
        String positiveText = (editingCity == null) ? "Add" : "OK";

        return builder
                .setView(view)
                .setTitle(title)
                .setNegativeButton("Cancel", null)
                .setPositiveButton(positiveText, (dialog, which) -> {
                    String cityName = editCityName.getText().toString();
                    String provinceName = editProvinceName.getText().toString();

                    if (editingCity == null) {
                        // Add mode
                        listener.addCity(new City(cityName, provinceName));
                    } else {
                        // Edit mode (update same object)
                        editingCity.setName(cityName);
                        editingCity.setProvince(provinceName);
                        listener.refreshCities();
                    }
                })
                .create();
    }
}
