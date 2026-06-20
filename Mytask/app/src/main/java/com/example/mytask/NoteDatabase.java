package com.example.mytask;

import android.provider.ContactsContract;

import androidx.room.Database;
import androidx.room3.RoomDatabase;

@Database(entities = {Note.class}, version = 1)
public abstract class NoteDatabase extends RoomDatabase {
    public abstract NoteDao noteDao();
}