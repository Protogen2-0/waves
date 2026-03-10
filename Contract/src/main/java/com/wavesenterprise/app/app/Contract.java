package com.wavesenterprise.app.app;
import com.wavesenterprise.app.api.*;
import com.wavesenterprise.app.domain.*;
import com.wavesenterprise.sdk.contract.api.annotation.ContractAction;
import com.wavesenterprise.sdk.contract.api.annotation.ContractHandler;
import com.wavesenterprise.sdk.contract.api.annotation.ContractInit;
import com.wavesenterprise.sdk.contract.api.domain.ContractCall;
import com.wavesenterprise.sdk.contract.api.state.ContractState;
import com.wavesenterprise.sdk.contract.api.state.TypeReference;
import com.wavesenterprise.sdk.contract.api.state.mapping.Mapping;

import static com.wavesenterprise.app.api.IContract.keys.USER_MAPPING;

@ContractHandler
public class Contract {
    private ContractCall call;
    private ContractState state;

    private Mapping<User> users;

    public Contract(ContractState state, ContractCall call){
        this.call = call;
        this.state = state;

        this.users = state.getMapping(new TypeReference<User>(){}, USER_MAPPING);
    }

    public void createUser(String address, String name, int age, String password, int balance){
        User user = new User(name, age, password, address, balance);
        users.put(address, user);
    }

    @ContractInit
    public void init(){
        createUser("3NgZesy9RTcCvqJ5B3KU2R3fyYQcxQRm6fF", "Igor", 20, "strongPassword", 1000);
    }

    public User getUserOrThrow(String address){
        return users.tryGet(address)
                .orElseThrow(()-> new IllegalStateException("user not found"));
    }

    @ContractAction
    public void registration(String name, int age, String password){
        createUser(call.getCaller(), name, age, password, 0);
    }

    @ContractAction
    public void changePersonalInfo(String name, int age, String password){
        User user = getUserOrThrow(call.getCaller());
        user.setName(name);
        user.setAge(age);
        user.setPassword(password);
        users.put(call.getCaller(), user);
    }
}
