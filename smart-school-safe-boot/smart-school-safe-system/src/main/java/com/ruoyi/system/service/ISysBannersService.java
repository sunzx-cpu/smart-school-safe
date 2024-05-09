package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.SysBanners;

/**
 * 轮播图Service接口
 * 
 * @author sunzx
 * @date 2024-05-07
 */
public interface ISysBannersService 
{
    /**
     * 查询轮播图
     * 
     * @param id 轮播图主键
     * @return 轮播图
     */
    public SysBanners selectSysBannersById(Long id);

    /**
     * 查询轮播图列表
     * 
     * @param sysBanners 轮播图
     * @return 轮播图集合
     */
    public List<SysBanners> selectSysBannersList(SysBanners sysBanners);

    /**
     * 新增轮播图
     * 
     * @param sysBanners 轮播图
     * @return 结果
     */
    public boolean insertSysBanners(SysBanners sysBanners);

    /**
     * 修改轮播图
     * 
     * @param sysBanners 轮播图
     * @return 结果
     */
    public boolean updateSysBanners(SysBanners sysBanners);

    /**
     * 批量删除轮播图
     * 
     * @param ids 需要删除的轮播图主键集合
     * @return 结果
     */
    public boolean deleteSysBannersByIds(Long[] ids);

    /**
     * 删除轮播图信息
     * 
     * @param id 轮播图主键
     * @return 结果
     */
    public boolean deleteSysBannersById(Long id);
}
