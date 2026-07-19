//package com.thinktube.thinktube_backend.config;
//
//import org.springframework.context.annotation.Configuration;
//import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
//import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
//
//@Configuration
//public class WebConfig implements WebMvcConfigurer {
//
//    @Override
//    public void addResourceHandlers(ResourceHandlerRegistry registry) {
//        registry.addResourceHandler("/uploads/**")
//                .addResourceLocations("file:uploads/");
//    }
//}

package com.thinktube.thinktube_backend.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {

        // Profile, logo, banner
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:uploads/");

        // Videos
        registry.addResourceHandler("/videos/**")
                .addResourceLocations("file:D:/thinktube_videos/videos/");

        // Thumbnails
        registry.addResourceHandler("/thumbnails/**")
                .addResourceLocations("file:D:/thinktube_videos/thumbnails/");
    }
}