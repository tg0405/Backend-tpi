package services;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import models.DistanciaInfo;

@Service
@RequiredArgsConstructor
public class GeoService {

    private static final double RADIO_TIERRA_KM = 6371.0;

    public DistanciaInfo calcularDistancia(String origen, String destino) {
        String[] origenCoords = origen.split(",");
        String[] destinoCoords = destino.split(",");

        double lon1 = Double.parseDouble(origenCoords[0]);
        double lat1 = Double.parseDouble(origenCoords[1]);
        double lon2 = Double.parseDouble(destinoCoords[0]);
        double lat2 = Double.parseDouble(destinoCoords[1]);

        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);

        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                 + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                 * Math.sin(dLon / 2) * Math.sin(dLon / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        double distanciaMetros = RADIO_TIERRA_KM * c * 1000;
        double duracionSegundos = (distanciaMetros / 1000) / 60 * 3600;
        return new DistanciaInfo(distanciaMetros, duracionSegundos);
    }
}

