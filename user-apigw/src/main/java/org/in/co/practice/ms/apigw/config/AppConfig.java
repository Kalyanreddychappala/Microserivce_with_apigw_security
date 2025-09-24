package org.in.co.practice.ms.apigw.config;



import org.in.co.practice.ms.apigw.filter.RequestFilter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;


@Configuration
public class AppConfig {
	
	@Value("${create.user.url}")
	private String createUserUrl;
	@Value("${update.user.url}")
	private String updateUserUrl;
	@Value("${get.single.record.url}")
	private String getSingleRecordUrl;
	@Value("${get.all.url}")
	private String getAllUrl;
	@Value("${delete.user.url}")
	private String deleteUserUrl;
	@Value("${login.user.url}")
	private String loginUserUrl;
	
	@Bean
	public RouteLocator customRouteLocator(RouteLocatorBuilder builder,RequestFilter requestFilter) {
		
		return builder.routes().route("user registration",r->r.path("/users")
				.and().method(HttpMethod.POST)
				.uri(createUserUrl))
				
				.route("user update",r->r.path("/users/**")
				.and().method(HttpMethod.PUT)
				.filters(f->f.filter(requestFilter))
				.uri(updateUserUrl))
				
				
				.route("user-read-all",r->r.path("/allusers")
						.and().method(HttpMethod.GET)
						.filters(f->f.filter(requestFilter))
						.uri(getAllUrl))
				
				
				.route("user-read-single-record",r->r.path("/users/**")
				.and().method(HttpMethod.GET)
				.filters(f->f.filter(requestFilter))
				.uri(getSingleRecordUrl))
				
				.route("user delete",r->r.path("/users/**")
				.and().method(HttpMethod.DELETE)
				.filters(f->f.filter(requestFilter))
				.uri(deleteUserUrl))
				
				.route("user login",r->r.path("/login")
				.and().method(HttpMethod.POST)
				.uri(loginUserUrl))				
				.build();
		
	}

}
