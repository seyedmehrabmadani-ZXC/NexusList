package com.example.nexuslist;

import android.os.Bundle;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ListView listView;
    private ArrayList<UserModel> arrayList;
    private ListAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView_main);
        arrayList = new ArrayList<>();

        loadData();
        adapter = new ListAdapter(MainActivity.this, arrayList);
        listView.setAdapter(adapter);
    }

    private void loadData() {
        arrayList.add(new UserModel("Arshia Gh", "Senior Android Developer", R.mipmap.ic_launcher));
        arrayList.add(new UserModel("Sara M.", "Product Manager", R.mipmap.ic_launcher));
        arrayList.add(new UserModel("Pouya K.", "Full Stack Developer", R.mipmap.ic_launcher));
        arrayList.add(new UserModel("Negin A.", "UI/UX Designer", R.mipmap.ic_launcher));
        arrayList.add(new UserModel("Mehdi R.", "Database Admin", R.mipmap.ic_launcher));
        arrayList.add(new UserModel("Zahra T.", "Digital Marketer", R.mipmap.ic_launcher));
        arrayList.add(new UserModel("Ali B.", "Network Engineer", R.mipmap.ic_launcher));
        arrayList.add(new UserModel("Maryam J.", "Data Analyst", R.mipmap.ic_launcher));
        arrayList.add(new UserModel("Reza D.", "Cyber Security", R.mipmap.ic_launcher));
        arrayList.add(new UserModel("Hooman S.", "Software Architect", R.mipmap.ic_launcher));
    }
}