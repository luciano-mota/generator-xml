package processadorxml;

import java.lang.reflect.Field;

public class XMLProcessor {

    public static String generateXML(Object obj) throws Exception {
        StringBuilder str = new StringBuilder();

        str.append("<xml version=\"1.0\">\n");

        Field[] atributos = obj.getClass().getDeclaredFields();

        for (Field atr : atributos) {
            if (!atr.canAccess(obj)) {
                atr.setAccessible(true);
            }
            str.append("<"+atr.getName()+">" + atr.get(obj) + "</"+atr.getName()+">\n");
        }

        str.append("</xml>\n");

        return str.toString();
    }
}
