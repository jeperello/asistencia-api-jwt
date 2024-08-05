package com.gestion.asistencia.provider;

import com.gestion.asistencia.dto.WeatherDto;
import com.gestion.asistencia.dto.WeatherResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WeatherApiProvider {
	@Value("${external.api.lat}")
	private String apiLat;
	@Value("${external.api.lon}")
	private String apiLon;
	@Value("${external.api.key.url}")
	private String apiKeyUrl;
    @Autowired
    protected RestTemplate restTemplate;
	
	public WeatherDto getWeather(){
		// TODO chequear cantidades de reintentos
		WeatherResponseDto res =  restTemplate.getForObject("https://api.openweathermap.org/data/2.5/weather?lat="
				+apiLat+"&lon="+apiLon+"&APPID="+apiKeyUrl, WeatherResponseDto.class);
		return res.getWeather().get(0);
	}
	
	public Boolean isRaining() {
		WeatherDto weather = this.getWeather();
		return "RAIN".equals(weather.getMain());
	}
}
