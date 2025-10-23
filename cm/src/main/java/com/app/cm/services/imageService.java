package com.app.cm.services;

import org.springframework.web.multipart.MultipartFile;

public interface imageService {
    String uploadImg(MultipartFile image);

    String getImgUrlFromPublicId(String publicId);

}
