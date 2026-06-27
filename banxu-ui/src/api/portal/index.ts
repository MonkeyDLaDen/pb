import request from '@/utils/request';

const TOKEN_KEY = 'DUTY_PORTAL_TOKEN';

export const getPortalToken = () => localStorage.getItem(TOKEN_KEY);
export const setPortalToken = (token: string) => localStorage.setItem(TOKEN_KEY, token);
export const removePortalToken = () => localStorage.removeItem(TOKEN_KEY);

const portalHeaders = () => ({ 'Portal-Token': getPortalToken() || '', isToken: false });

export const portalLogin = (data: any) =>
  request({ url: '/portal/auth/login', method: 'post', headers: { isToken: false }, data });
export const portalProfile = () => request({ url: '/portal/auth/profile', method: 'get', headers: portalHeaders() });
export const portalLogout = () => request({ url: '/portal/auth/logout', method: 'post', headers: portalHeaders() });
export const portalWeekSchedule = (weekStart: string) =>
  request({ url: '/portal/duty/schedule/week', method: 'get', headers: portalHeaders(), params: { weekStart } });
export const portalLeave = (data: any) => request({ url: '/portal/duty/leave', method: 'post', headers: portalHeaders(), data });
export const portalSwap = (data: any) => request({ url: '/portal/duty/swap', method: 'post', headers: portalHeaders(), data });
