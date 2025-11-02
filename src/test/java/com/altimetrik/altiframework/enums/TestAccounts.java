package com.altimetrik.altiframework.enums;

public enum TestAccounts {
    TEST_ACCOUNTS_1("TEST_ACCOUNTS_1","dex.automation001@altimetrik.com"),
    TEST_ACCOUNTS_2("TEST_ACCOUNTS_2","dex.automation002@altimetrik.com"),
    TEST_ACCOUNTS_3("TEST_ACCOUNTS_3","dex.automation003@altimetrik.com");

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
