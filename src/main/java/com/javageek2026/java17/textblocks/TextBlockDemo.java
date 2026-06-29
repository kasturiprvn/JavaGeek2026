package com.javageek2026.java17.textblocks;

public class TextBlockDemo {

    public static void main(String...s){
        String textBlock = """
                This is a text block example in Java 17.
                It allows you to create multi-line string literals without the need for escape characters.
                You can use it to write HTML, JSON, or any other type of text that spans multiple lines.
                """;

        String htmlTextBlock = """
                <html>
                    <body>
                        <h1>Hello, World!</h1>
                        <p>This is a text block example in Java 17.</p>
                    </body>
                </html>
                """;
        System.out.println(htmlTextBlock);

        String jsonTextBlock = """   
                            {                     {
                            "name": "John Doe",
                            "age": 30,
                            "city": "New York"
                            }
                       """;
        System.out.println(jsonTextBlock);

        String sqlQuery = """
                SELECT id, name, email
                FROM users
                WHERE status = 'active'
                  AND registered_date > '2023-01-01'
                ORDER BY name;
                """;
        System.out.println("\nText Block SQL:\n" + sqlQuery);
    }
}
