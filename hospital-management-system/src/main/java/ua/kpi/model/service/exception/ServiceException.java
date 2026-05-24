package ua.kpi.model.service.exception;

import ua.kpi.exception.ApplicationException;
import ua.kpi.utils.ErrorsMessages;

public class ServiceException extends ApplicationException {
    public ServiceException(){ super(ErrorsMessages.SERVICE_ERROR); }
    public ServiceException(String messageKey) { super(messageKey); }
    public ServiceException(Exception cause) { super(ErrorsMessages.SERVICE_ERROR, cause); }
}