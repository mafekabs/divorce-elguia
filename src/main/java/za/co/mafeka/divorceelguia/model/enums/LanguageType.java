package za.co.mafeka.divorceelguia.model.enums;

import lombok.Getter;

@Getter
public enum LanguageType {
    ENGLISH("English"),
    SESOTHO("Sesotho"),
    AFRIKAANS("Afrikaans"),
    Xhoza("Xhoza");

    private final String language;

    LanguageType(String language) {
        this.language = language;
    }

    public static LanguageType getByType(String typeValue) {
        if(typeValue == null) {
            return null;
        }

        for(LanguageType type: values()) {
            if(type.getLanguage().equals(typeValue)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Unknown LanguageType: " + typeValue);
    }
}