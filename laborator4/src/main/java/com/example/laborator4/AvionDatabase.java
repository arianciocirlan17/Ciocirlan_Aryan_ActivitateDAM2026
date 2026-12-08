package com.example.laborator4;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Avion.class}, version = 1)
public abstract class AvionDatabase extends RoomDatabase {

    private static AvionDatabase instanta;

    public abstract AvionDAO avionDao();

    public static synchronized AvionDatabase getInstance(Context context) {
        if (instanta == null) {
            instanta = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AvionDatabase.class,
                            "avioane.db")
                    .allowMainThreadQueries()
                    .build();
        }
        return instanta;
    }
}