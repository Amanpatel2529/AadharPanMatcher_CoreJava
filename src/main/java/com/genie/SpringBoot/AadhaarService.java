package com.genie.SpringBoot;

import java.util.HashMap;
import java.util.Map;

public class AadhaarService {

    private static Map<String,Aadhaar> aadhaarMap=new HashMap<>();
    static {
        aadhaarMap.put("1232332234",new Aadhaar("1232332234",
                "Ashwani","Mr Anil Kumar","Agra"));
        aadhaarMap.put("1232332236",new Aadhaar("1232332236",
                "Chetan","Mr Mahesh ji","Delhi"));

        aadhaarMap.put("779695068959", new Aadhaar("779695068959",
                "Aman", "Mr. Jakir Patel", "A.Nagar"));
    }

    public Aadhaar getAadhaarByNumber(String aadhaarNumber)
    {
        return aadhaarMap.get(aadhaarNumber);
    }
}