package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.SysErrorRecords;

/**
 * 异常记录Service接口
 * 
 * @author sunzx
 * @date 2024-05-07
 */
public interface ISysErrorRecordsService 
{
    /**
     * 查询异常记录
     * 
     * @param id 异常记录主键
     * @return 异常记录
     */
    public SysErrorRecords selectSysErrorRecordsById(String id);

    /**
     * 查询异常记录列表
     * 
     * @param sysErrorRecords 异常记录
     * @return 异常记录集合
     */
    public List<SysErrorRecords> selectSysErrorRecordsList(SysErrorRecords sysErrorRecords);

    /**
     * 新增异常记录
     * 
     * @param sysErrorRecords 异常记录
     * @return 结果
     */
    public boolean insertSysErrorRecords(SysErrorRecords sysErrorRecords);

    /**
     * 修改异常记录
     * 
     * @param sysErrorRecords 异常记录
     * @return 结果
     */
    public boolean updateSysErrorRecords(SysErrorRecords sysErrorRecords);

    /**
     * 批量删除异常记录
     * 
     * @param ids 需要删除的异常记录主键集合
     * @return 结果
     */
    public boolean deleteSysErrorRecordsByIds(String[] ids);

    /**
     * 删除异常记录信息
     * 
     * @param id 异常记录主键
     * @return 结果
     */
    public boolean deleteSysErrorRecordsById(String id);
}
