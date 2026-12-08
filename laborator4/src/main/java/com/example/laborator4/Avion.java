package com.example.laborator4;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "Avion")
public class Avion implements Parcelable {
    @PrimaryKey(autoGenerate = true)
    private int id;

    @ColumnInfo(name = "model")
    private String model;

    private boolean areMotorReactie;

    private String tipUtilizare;

    private String producator;

    private float rating;

    private boolean esteInServiciu;

    public Avion(String model, boolean areMotorReactie, String tipUtilizare, String producator, float rating, boolean esteInServiciu) {
        this.model = model;
        this.areMotorReactie = areMotorReactie;
        this.tipUtilizare = tipUtilizare;
        this.producator = producator;
        this.rating = rating;
        this.esteInServiciu = esteInServiciu;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public boolean getAreMotorReactie() {
        return areMotorReactie;
    }

    public void setAreMotorReactie(boolean areMotorReactie) {
        this.areMotorReactie = areMotorReactie;
    }

    public String getTipUtilizare() {
        return tipUtilizare;
    }

    public void setTipUtilizare(String tipUtilizare) {
        this.tipUtilizare = tipUtilizare;
    }

    public String getProducator() {
        return producator;
    }

    public void setProducator(String producator) {
        this.producator = producator;
    }

    public float getRating() {
        return rating;
    }

    public void setRating(float rating) {
        this.rating = rating;
    }

    public boolean isEsteInServiciu() {
        return esteInServiciu;
    }

    public void setEsteInServiciu(boolean esteInServiciu) {
        this.esteInServiciu = esteInServiciu;
    }

    @Override
    public String toString() {
        return "Avion{" +
                "model='" + model + '\'' +
                ", producator='" + producator + '\'' +
                ", tipUtilizare='" + tipUtilizare + '\'' +
                ", areMotorReactie=" + areMotorReactie +
                ", esteInServiciu=" + esteInServiciu +
                ", rating=" + rating +
                '}';
    }

    @Ignore
    protected Avion(Parcel in) {
        id = in.readInt();
        model = in.readString();
        areMotorReactie = in.readByte() != 0;
        tipUtilizare = in.readString();
        producator = in.readString();
        rating = in.readFloat();
        esteInServiciu = in.readByte() != 0;
    }

    public static final Creator<Avion> CREATOR = new Creator<Avion>() {
        @Override
        public Avion createFromParcel(Parcel in) {
            return new Avion(in);
        }

        @Override
        public Avion[] newArray(int size) {
            return new Avion[size];
        }
    };

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeInt(id);
        dest.writeString(model);
        dest.writeByte((byte) (areMotorReactie ? 1 : 0));
        dest.writeString(tipUtilizare);
        dest.writeString(producator);
        dest.writeFloat(rating);
        dest.writeByte((byte) (esteInServiciu ? 1 : 0));
    }
}