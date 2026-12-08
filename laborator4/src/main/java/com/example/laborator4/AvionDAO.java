package com.example.laborator4;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface AvionDAO{
    @Insert
    long insertAvion(Avion avion);

    @Query("Select * FROM Avion")
    List<Avion> getAllAvioane();

    @Query("Select * FROM Avion Where producator= :producator")
    List<Avion> getByProducator(String producator);

    @Query("SELECT * FROM Avion Where rating>= :ratingMinim")
    List<Avion> getByRatingMinim(float ratingMinim);


    @Update
    void update(Avion avion);

    @Delete
    void delete(Avion avion);

    @Query("SELECT COUNT(*) FROM Avion")
    int count();

}

