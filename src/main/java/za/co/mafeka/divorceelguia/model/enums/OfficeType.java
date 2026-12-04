package za.co.mafeka.divorceelguia.model.enums;

import lombok.Getter;

@Getter
public enum OfficeType {
    LEGAL_AID("Legal Aid"),
    LAW_CLINIC("Law Clinic"),
    FAMILY_ADVOCATE("Family Advocate"),
    MAINTENANCE_COURT("Maintenance Court"),
    CCMA("CCMA"),
    ADVICE_OFFICE("Advice Office"),
    PRO_BONO("Pro Bono"),
    PRIVATE_ATTORNEY("Private Attorney");

    private final String office;

    OfficeType(String officeType) {
        this.office = officeType;
    }

    public static OfficeType getByType(String type) {
        if(type == null) {
            return null;
        }
        for (OfficeType officeType: values()) {
            if(officeType.getOffice().equalsIgnoreCase(type)) {
                return officeType;
            }
        }
        throw new IllegalArgumentException("Unknown OfficeType: " + type);
    }
}
