
package com.ee.gastosjson;

import org.json.JSONObject;

public class GastosJSON {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        JSONObject jo = new JSONObject("{ \"abc\" : \"def\" }");
        System.out.println(jo);
    }
}
