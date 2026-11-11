package GestionServicios;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.ArrayList;
import java.util.regex.Pattern;

public class Loader {
    // client_id, last_name, first_name, service_due_date, contract_ref, email
    // 102, Ann, Mary, 2026/11/02, SRV-44210, mary.ann@foobar.com
    private static final Pattern NAME_PATTERN =
            Pattern.compile("[\\p{L}]+(?:[ '\\u2019-][\\p{L}]+)*");
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}");
    private static final Pattern REF_PATTERN = Pattern.compile("SRV-\\d{5}");
    private static final Pattern CLIENT_ID_PATTERN = Pattern.compile("\\d+");
    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("uuuu/MM/dd").withResolverStyle(ResolverStyle.STRICT);

    protected ArrayList<String[]> data = new ArrayList<>();

    public ArrayList<String[]> getData() {
        return data;
    }

    protected String[] validateRow(String[] fields) {
        if (fields == null || fields.length != 6) {
            return null;
        }

        String[] row = new String[fields.length];
        for (int i = 0; i < fields.length; i++) {
            if (fields[i] == null) {
                return null;
            }
            row[i] = fields[i].trim();
        }

        if (!checkClientId(row[0])
                || !checkString(row[1])
                || !checkString(row[2])
                || !checkDate(row[3])
                || !checkREF(row[4])
                || !checkEmail(row[5])) {
            return null;
        }
        return row;
    }

    protected boolean checkClientId(String clientId) {
        return clientId != null && CLIENT_ID_PATTERN.matcher(clientId.trim()).matches();
    }

    protected boolean checkDate(String date) {
        if (date == null || date.isBlank()) {
            return false;
        }
        try {
            LocalDate.parse(date.trim(), DATE_FORMAT);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

   protected  boolean checkString(String string) {
        return string != null && NAME_PATTERN.matcher(string.trim()).matches();
    }

    protected boolean checkEmail(String email) {
        return email != null && EMAIL_PATTERN.matcher(email.trim()).matches();
    }

    protected boolean checkREF(String ref) {
        return ref != null && REF_PATTERN.matcher(ref.trim()).matches();
    }
}
