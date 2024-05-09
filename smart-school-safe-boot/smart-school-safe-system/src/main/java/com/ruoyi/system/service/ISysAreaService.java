package com.ruoyi.system.service;

import com.ruoyi.system.domain.SysArea;

import java.util.List;

/**
 * 区域Service接口
 * 
 * @author sunzx
 * @date 2024-05-07
 */
public interface ISysAreaService 
{
    /**
     * 查询区域
     * 
     * @param id 区域主键
     * @return 区域
     */
    public SysArea selectSysAreaById(Long id);

    /**
     * 查询区域列表
     * 
     * @param sysArea 区域
     * @return 区域集合
     */
    public List<SysArea> selectSysAreaList(SysArea sysArea);

    /**
     * 新增区域
     * 
     * @param sysArea 区域
     * @return 结果
     */
    public boolean insertSysArea(SysArea sysArea);

    /**
     * 修改区域
     * 
     * @param sysArea 区域
     * @return 结果
     */
    public boolean updateSysArea(SysArea sysArea);

    /**
     * 批量删除区域
     * 
     * @param ids 需要删除的区域主键集合
     * @return 结果
     */
    public boolean deleteSysAreaByIds(String[] ids);

    /**
     * 删除区域信息
     * 
     * @param id 区域主键
     * @return 结果
     */
    public boolean deleteSysAreaById(String id);
}
