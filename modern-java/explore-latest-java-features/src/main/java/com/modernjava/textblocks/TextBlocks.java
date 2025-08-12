package com.modernjava.textblocks;

public class TextBlocks {



    public static String multiLineString() {

        var multiLine = "This is a\n" +
                "    multiline string\n" +
                "with newlines inside";

        return  multiLine;
    }

    public static String multiLineStringV2() {

        var multiLine = """
                This is a
                multiline string
                with newlines inside
               """;

        return  multiLine;
    }

    public static String multiLineStringWithFormat(String name) {

        var multiLine = """
                Hello, %s! 
                This is a
                multiline string
                with newlines inside
               """.formatted(name);

        return  multiLine;
    }

    public static String multiLineStringSQL() {

        var multiLine = """
                Select * from employee
                where first_name = 'andrea'
                where last_name = 'nunez'
               """;

        return  multiLine;
    }

    public static String multiLineStringJSON() {

        var multiLine = """
                {
                "order_id" : 12345,
                "status" : "DELIVERED",
                "final_charge" : 99.99
                }
               """;

        return  multiLine;
    }


    public static void main(String[] args) {

        System.out.println("multiLineString = \n" + multiLineString());
        System.out.println("multiLineStringV2 = \n" + multiLineStringV2());
        System.out.println("multiLineStringWithFormat = \n" + multiLineStringWithFormat("Andrea"));
        System.out.println("multiLineStringSQL = \n" + multiLineStringSQL());
        System.out.println("multiLineStringJSON = \n" + multiLineStringJSON());


    }
}
