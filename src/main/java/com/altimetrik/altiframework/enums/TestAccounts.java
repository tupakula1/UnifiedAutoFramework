package com.altimetrik.altiframework.enums;

public enum TestAccounts {
    DEX001("DEX001","dex.automation001@altimetrik.com");

    private final String key;
    private final String email;

    TestAccounts(String key,String email){
        this.key = key;
        this.email = email;
    }

    public String getKey(){
        return key;
    }
    public String getEmail(){
        return email;
    }

    public static String getEmailAddress(String key){
        for(TestAccounts account : TestAccounts.values()){
            if(account.getKey().equalsIgnoreCase(key)){
                return  account.getEmail();
            }
        }
        throw new IllegalArgumentException("No account found for key :" + key);
    }
}
