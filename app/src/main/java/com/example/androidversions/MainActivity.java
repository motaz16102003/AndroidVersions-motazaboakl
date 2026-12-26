package com.example.androidversions;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.text.Collator;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private final List<AndroidVersion> all = new ArrayList<>();
    private final List<AndroidVersion> shown = new ArrayList<>();
    private VersionAdapter adapter;
    private String query = "";
    private boolean byName = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        loadData();
        shown.addAll(all);

        RecyclerView recycler = findViewById(R.id.recycler);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        adapter = new VersionAdapter(shown);
        recycler.setAdapter(adapter);

        Button sortButton = findViewById(R.id.sortButton);
        sortButton.setOnClickListener(v -> {
            byName = !byName;
            if (byName) {
                Collator collator = Collator.getInstance(java.util.Locale.ENGLISH);
                all.sort((a, b) -> collator.compare(a.codeName, b.codeName));
            } else {
                all.sort((a, b) -> Double.compare(number(b), number(a)));
            }
            sortButton.setText(byName ? "Sort by version" : "Sort by name");
            refresh();
        });

        SearchView search = findViewById(R.id.search);
        search.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String text) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String text) {
                query = text.trim().toLowerCase();
                refresh();
                return true;
            }
        });
    }

    // "4.1-4.3.1" -> 4.1
    private double number(AndroidVersion item) {
        return Double.parseDouble(item.version.split("-")[0]);
    }

    private void refresh() {
        shown.clear();
        for (AndroidVersion item : all) {
            if (item.codeName.toLowerCase().contains(query) || item.version.contains(query)) {
                shown.add(item);
            }
        }
        adapter.notifyDataSetChanged();
    }

    private void loadData() {
        all.add(new AndroidVersion(R.drawable.donut, "Donut", "1.6"));
        all.add(new AndroidVersion(R.drawable.eclair, "Éclair", "2.0-2.1"));
        all.add(new AndroidVersion(R.drawable.froyo, "Froyo", "2.2-2.2.3"));
        all.add(new AndroidVersion(R.drawable.gingerbread, "Gingerbread", "2.3-2.3.7"));
        all.add(new AndroidVersion(R.drawable.honeycomb, "Honeycomb", "3.0-3.2.6"));
        all.add(new AndroidVersion(R.drawable.icecream, "Ice Cream Sandwich", "4.0-4.0.4"));
        all.add(new AndroidVersion(R.drawable.jellybean, "Jelly Bean", "4.1-4.3.1"));
        all.add(new AndroidVersion(R.drawable.kitkat, "KitKat", "4.4-4.4.4"));
        all.add(new AndroidVersion(R.drawable.lollipop, "Lollipop", "5.0-5.1.1"));
        all.add(new AndroidVersion(R.drawable.marshmallow, "Marshmallow", "6.0-6.0.1"));
        all.add(new AndroidVersion(R.drawable.nougat, "Nougat", "7.0-7.1.2"));
        all.add(new AndroidVersion(R.drawable.oreo, "Oreo", "8.0-8.1"));
    }
}
