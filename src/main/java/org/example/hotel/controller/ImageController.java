package org.example.hotel.controller;

import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping("/images")
public class ImageController {

    @GetMapping("/{imageName}")
    public ResponseEntity<Resource> getImage(@PathVariable String imageName) throws IOException {
        try {
            Resource resource = new ClassPathResource("static/images/" + imageName);
            
            if (resource.exists()) {
                return ResponseEntity.ok()
                    .contentType(MediaType.IMAGE_JPEG)
                    .body(resource);
            } else {
                // Retour à l'image par défaut ou erreur 404
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    // Fournir des points de terminaison d'image par défaut
    @GetMapping("/room-single-luxury.jpg")
    public ResponseEntity<Resource> getSingleLuxuryRoom() {
        return getImageResponse("room-single-luxury.jpg");
    }
    
    @GetMapping("/room-double-luxury.jpg")
    public ResponseEntity<Resource> getDoubleLuxuryRoom() {
        return getImageResponse("room-double-luxury.jpg");
    }
    
    @GetMapping("/default-room.jpg")
    public ResponseEntity<Resource> getDefaultRoom() {
        return getImageResponse("default-room.jpg");
    }
    
    private ResponseEntity<Resource> getImageResponse(String imageName) {
        try {
            Resource resource = new ClassPathResource("static/images/" + imageName);
            if (resource.exists()) {
                return ResponseEntity.ok()
                    .contentType(MediaType.IMAGE_JPEG)
                    .body(resource);
            }
        } catch (Exception e) {
            
        }
        return ResponseEntity.notFound().build();
    }
}