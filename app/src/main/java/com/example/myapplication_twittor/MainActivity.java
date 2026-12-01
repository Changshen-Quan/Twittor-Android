package com.example.myapplication_twittor;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class MainActivity extends AppCompatActivity {

    private FollowGraph followGraph = new FollowGraph();

    public FollowGraph getFollowGraph() {
        return followGraph;
    }

    public void saveGraph() {
        try (FileOutputStream fos =
                     openFileOutput("follow_graph.dat", MODE_PRIVATE);
             ObjectOutputStream oos =
                     new ObjectOutputStream(fos)) {

            oos.writeObject(followGraph);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void loadGraph() {
        try (FileInputStream fis =
                     openFileInput("follow_graph.dat");
             ObjectInputStream ois =
                     new ObjectInputStream(fis)) {

            followGraph = (FollowGraph) ois.readObject();

        } catch (FileNotFoundException e) {
            //First Launch

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        loadGraph();

        setContentView(R.layout.activity_main);

        BottomNavigationView bottomNavigation =
                findViewById(R.id.bottomNavigation);

        bottomNavigation.setOnItemSelectedListener(item -> {

            if (item.getItemId() == R.id.nav_users) {
                getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragmentContainer,
                                new UsersFragment())
                        .commit();

            } else if (item.getItemId() == R.id.nav_connections) {
                getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragmentContainer,
                                new ConnectionsFragment())
                        .commit();

            } else if (item.getItemId() == R.id.nav_graph) {
                getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragmentContainer,
                                new GraphFragment())
                        .commit();

            } else {
                return false;
            }

            return true;
        });

        if (savedInstanceState == null) {
            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragmentContainer,
                            new UsersFragment())
                    .commit();
        }
    }
}
