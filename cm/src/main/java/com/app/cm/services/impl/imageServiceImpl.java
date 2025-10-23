package com.app.cm.services.impl;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.app.cm.helper.AppConstants;
import com.app.cm.services.imageService;
import com.cloudinary.Cloudinary;
import com.cloudinary.Transformation;
import com.cloudinary.utils.ObjectUtils;

@Service
public class imageServiceImpl implements imageService {

    @Autowired
    private Cloudinary cloudinary;

    @Override
    public String uploadImg(MultipartFile image) {
        
        // UPLOADING IMAGE TO SERVER
        // RETURNS URL OF THE IMAGE
        // IMPLEMENTATION CLOUDANARY / AWS S3

        String fileName = UUID.randomUUID().toString();

        try {
            byte[] data = new byte[image.getInputStream().available()];
            image.getInputStream().read(data);
            cloudinary.uploader().upload(data, ObjectUtils.asMap(
                "public_id", fileName

            ));

            return this.getImgUrlFromPublicId(fileName);
        } catch (Exception e) {
            e.printStackTrace();
            return null;          
        }

    }

    @Override
    public String getImgUrlFromPublicId(String publicId) {

        return cloudinary
        .url()
        .transformation(
            new Transformation<>()
            .width(AppConstants.CONTACT_IMAGE_WIDTH)
            .height(AppConstants.CONTACT_IMAGE_HEIGHT)
            .crop(AppConstants.CONTACT_IMAGE_CROP)
        )
        .generate(publicId);
    }


    

}
