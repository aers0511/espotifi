package com.bda.repository;

import java.util.regex.Pattern;

import org.bson.BsonRegularExpression;

final class TextoRegex {

    private TextoRegex() {
    }

    static BsonRegularExpression contiene(String texto) {
        return new BsonRegularExpression(Pattern.quote(texto), "i");
    }

    static BsonRegularExpression igualA(String texto) {
        return new BsonRegularExpression("^" + Pattern.quote(texto) + "$", "i");
    }
}
