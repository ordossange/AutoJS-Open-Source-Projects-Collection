package com.securitycenter.systemhelper.pluginclient;

import com.google.gson.JsonObject;

/**
 * Created by Stardust on May 11, 2017.
 */
public interface Handler {

    boolean handle(JsonObject data);
}
