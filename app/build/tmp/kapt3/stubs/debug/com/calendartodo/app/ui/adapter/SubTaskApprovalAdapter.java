package com.calendartodo.app.ui.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.calendartodo.app.data.remote.SubTaskSuggestion;
import com.calendartodo.app.databinding.ItemSubtaskApprovalBinding;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0015B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0002\u0010\u0006J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bJ\b\u0010\f\u001a\u00020\tH\u0016J\u001c\u0010\r\u001a\u00020\u000e2\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\tH\u0016J\u001c\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\tH\u0016R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2 = {"Lcom/calendartodo/app/ui/adapter/SubTaskApprovalAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/calendartodo/app/ui/adapter/SubTaskApprovalAdapter$VH;", "suggestions", "", "Lcom/calendartodo/app/data/remote/SubTaskSuggestion;", "(Ljava/util/List;)V", "selected", "", "", "getApprovedSuggestions", "", "getItemCount", "onBindViewHolder", "", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "VH", "app_debug"})
public final class SubTaskApprovalAdapter extends androidx.recyclerview.widget.RecyclerView.Adapter<com.calendartodo.app.ui.adapter.SubTaskApprovalAdapter.VH> {
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.calendartodo.app.data.remote.SubTaskSuggestion> suggestions = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.Set<java.lang.Integer> selected = null;
    
    public SubTaskApprovalAdapter(@org.jetbrains.annotations.NotNull()
    java.util.List<com.calendartodo.app.data.remote.SubTaskSuggestion> suggestions) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public com.calendartodo.app.ui.adapter.SubTaskApprovalAdapter.VH onCreateViewHolder(@org.jetbrains.annotations.NotNull()
    android.view.ViewGroup parent, int viewType) {
        return null;
    }
    
    @java.lang.Override()
    public int getItemCount() {
        return 0;
    }
    
    @java.lang.Override()
    public void onBindViewHolder(@org.jetbrains.annotations.NotNull()
    com.calendartodo.app.ui.adapter.SubTaskApprovalAdapter.VH holder, int position) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.calendartodo.app.data.remote.SubTaskSuggestion> getApprovedSuggestions() {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2 = {"Lcom/calendartodo/app/ui/adapter/SubTaskApprovalAdapter$VH;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "b", "Lcom/calendartodo/app/databinding/ItemSubtaskApprovalBinding;", "(Lcom/calendartodo/app/ui/adapter/SubTaskApprovalAdapter;Lcom/calendartodo/app/databinding/ItemSubtaskApprovalBinding;)V", "bind", "", "suggestion", "Lcom/calendartodo/app/data/remote/SubTaskSuggestion;", "position", "", "app_debug"})
    public final class VH extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
        @org.jetbrains.annotations.NotNull()
        private final com.calendartodo.app.databinding.ItemSubtaskApprovalBinding b = null;
        
        public VH(@org.jetbrains.annotations.NotNull()
        com.calendartodo.app.databinding.ItemSubtaskApprovalBinding b) {
            super(null);
        }
        
        public final void bind(@org.jetbrains.annotations.NotNull()
        com.calendartodo.app.data.remote.SubTaskSuggestion suggestion, int position) {
        }
    }
}