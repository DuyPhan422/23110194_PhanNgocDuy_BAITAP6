package vn.iotstar.baitapwebcurd.service;

import vn.iotstar.baitapwebcurd.entity.Video;

import java.util.List;

public interface VideoService {
    List<Video> findAll();
    Video save(Video entity);
    void deleteById(int id);
    List<Video> search(String keyword);
    Video findById(int id);
}
