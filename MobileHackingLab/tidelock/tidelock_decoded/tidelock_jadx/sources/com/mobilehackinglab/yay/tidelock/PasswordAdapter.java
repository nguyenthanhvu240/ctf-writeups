package com.mobilehackinglab.yay.tidelock;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PasswordAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014B)\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u000fH\u0016J\b\u0010\u0013\u001a\u00020\u000fH\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/mobilehackinglab/yay/tidelock/PasswordAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/mobilehackinglab/yay/tidelock/PasswordAdapter$ViewHolder;", "yayentriesyay", "", "Lcom/mobilehackinglab/yay/tidelock/PasswordEntry;", "yayonentryclickyay", "Lkotlin/Function1;", "", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "onCreateViewHolder", "yayparentyay", "Landroid/view/ViewGroup;", "yayviewtypeyay", "", "onBindViewHolder", "yayholderyay", "yaypositionyay", "getItemCount", "ViewHolder", "app_release"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class PasswordAdapter extends RecyclerView.Adapter<ViewHolder> {
    private final List<PasswordEntry> yayentriesyay;
    private final Function1<PasswordEntry, Unit> yayonentryclickyay;

    /* JADX WARN: Multi-variable type inference failed */
    public PasswordAdapter(List<PasswordEntry> yayentriesyay, Function1<? super PasswordEntry, Unit> yayonentryclickyay) {
        Intrinsics.checkNotNullParameter(yayentriesyay, "yayentriesyay");
        Intrinsics.checkNotNullParameter(yayonentryclickyay, "yayonentryclickyay");
        this.yayentriesyay = yayentriesyay;
        this.yayonentryclickyay = yayonentryclickyay;
    }

    /* JADX INFO: compiled from: PasswordAdapter.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/mobilehackinglab/yay/tidelock/PasswordAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "yayitemviewyay", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "yaywebsitetextviewyay", "Landroid/widget/TextView;", "getYaywebsitetextviewyay", "()Landroid/widget/TextView;", "yayusernametextviewyay", "getYayusernametextviewyay", "app_release"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    public static final class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView yayusernametextviewyay;
        private final TextView yaywebsitetextviewyay;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(View yayitemviewyay) {
            super(yayitemviewyay);
            Intrinsics.checkNotNullParameter(yayitemviewyay, "yayitemviewyay");
            View viewFindViewById = yayitemviewyay.findViewById(R.id.websiteTextView);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.yaywebsitetextviewyay = (TextView) viewFindViewById;
            View viewFindViewById2 = yayitemviewyay.findViewById(R.id.usernameTextView);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.yayusernametextviewyay = (TextView) viewFindViewById2;
        }

        public final TextView getYaywebsitetextviewyay() {
            return this.yaywebsitetextviewyay;
        }

        public final TextView getYayusernametextviewyay() {
            return this.yayusernametextviewyay;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup yayparentyay, int yayviewtypeyay) {
        Intrinsics.checkNotNullParameter(yayparentyay, "yayparentyay");
        View viewInflate = LayoutInflater.from(yayparentyay.getContext()).inflate(R.layout.password_entry_item, yayparentyay, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder yayholderyay, int yaypositionyay) {
        Intrinsics.checkNotNullParameter(yayholderyay, "yayholderyay");
        final PasswordEntry passwordEntry = this.yayentriesyay.get(yaypositionyay);
        yayholderyay.getYaywebsitetextviewyay().setText(passwordEntry.getWebsite());
        yayholderyay.getYayusernametextviewyay().setText(passwordEntry.getUsername());
        yayholderyay.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.mobilehackinglab.yay.tidelock.PasswordAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PasswordAdapter.onBindViewHolder$lambda$0(this.f$0, passwordEntry, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0(PasswordAdapter this$0, PasswordEntry yayentryyay, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(yayentryyay, "$yayentryyay");
        this$0.yayonentryclickyay.invoke(yayentryyay);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.yayentriesyay.size();
    }
}
