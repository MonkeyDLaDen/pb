import request from '@/utils/request';

export const dutyList = (name: string, params?: any) => request({ url: `/duty/${name}/list`, method: 'get', params });
export const dutyAdd = (name: string, data: any) => request({ url: `/duty/${name}`, method: 'post', data });
export const dutyUpdate = (name: string, data: any) => request({ url: `/duty/${name}`, method: 'put', data });
export const dutyRemove = (name: string, ids: string | number | Array<string | number>) =>
  request({ url: `/duty/${name}/${Array.isArray(ids) ? ids.join(',') : ids}`, method: 'delete' });

export const listScheduleItems = (params?: any) => request({ url: '/duty/schedule/item/list', method: 'get', params });
export const generateSchedule = (taskId: string | number) => request({ url: `/duty/schedule/${taskId}/generate`, method: 'post' });
export const submitSchedule = (taskId: string | number) => request({ url: `/duty/schedule/${taskId}/submit`, method: 'post' });
export const approveSchedule = (taskId: string | number) => request({ url: `/duty/schedule/${taskId}/approve`, method: 'post' });
export const rejectSchedule = (taskId: string | number, remark: string) =>
  request({ url: `/duty/schedule/${taskId}/reject`, method: 'post', params: { remark } });
export const syncHoliday = (yearValue: number, overwriteManual = false) =>
  request({ url: `/duty/calendar/sync/${yearValue}`, method: 'post', params: { overwriteManual } });
export const listSyncLog = (params?: any) => request({ url: '/duty/calendar/syncLog', method: 'get', params });
