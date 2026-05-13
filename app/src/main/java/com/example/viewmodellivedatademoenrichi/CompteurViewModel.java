package com.example.viewmodellivedatademoenrichi;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class CompteurViewModel extends ViewModel {

    private final MutableLiveData<Integer> compteurLive = new MutableLiveData<>();

    public CompteurViewModel() {
        compteurLive.setValue(0);
    }

    public void ajouter() {
        Integer actuel = compteurLive.getValue();
        if (actuel != null) compteurLive.setValue(actuel + 1);
    }

    public void soustraire() {
        Integer actuel = compteurLive.getValue();
        if (actuel != null) compteurLive.setValue(actuel - 1);
    }

    public void remettreAZero() {
        compteurLive.setValue(0);
    }

    public LiveData<Integer> getCompteur() {
        return compteurLive;
    }

    public void ajouterDepuisThread() {
        new Thread(() -> {
            Integer actuel = compteurLive.getValue();
            if (actuel != null) {
                compteurLive.postValue(actuel + 1);
            }
        }).start();
    }
}