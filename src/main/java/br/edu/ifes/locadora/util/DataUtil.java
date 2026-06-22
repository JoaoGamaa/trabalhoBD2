package br.edu.ifes.locadora.util;

import br.edu.ifes.locadora.model.PeriodoRelatorio;

import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;

public final class DataUtil {

    private DataUtil() {
    }

    public static String formatarMesAno(Integer mes, Integer ano) {
        return String.format("%02d/%04d", mes, ano);
    }

    public static String formatarPeriodo(PeriodoRelatorio periodo) {
        return formatarMesAno(periodo.getMesInicial(), periodo.getAnoInicial())
                + " ate "
                + formatarMesAno(periodo.getMesFinal(), periodo.getAnoFinal());
    }

    public static Timestamp inicioDoPeriodo(PeriodoRelatorio periodo) {
        LocalDateTime inicio = LocalDate.of(periodo.getAnoInicial(), periodo.getMesInicial(), 1).atStartOfDay();
        return Timestamp.valueOf(inicio);
    }

    public static Timestamp fimDoPeriodo(PeriodoRelatorio periodo) {
        LocalDate ultimoDia = LocalDate.of(periodo.getAnoFinal(), periodo.getMesFinal(), 1)
                .withDayOfMonth(LocalDate.of(periodo.getAnoFinal(), periodo.getMesFinal(), 1).lengthOfMonth());
        return Timestamp.valueOf(ultimoDia.atTime(23, 59, 59));
    }
}
